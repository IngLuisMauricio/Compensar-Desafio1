param(
    [string]$ContainerName = "Compensar-Desafio1-db",
    [string]$EnvFile = ".\deployment\database\.env",
    [string]$DatabaseName = $env:APP_DATABASE_NAME,
    [string]$DatabaseUser = $env:POSTGRES_USER,
    [string]$SqlFile = ".\deployment\database\user_manager_db\02_create_admin_user.sql",
    [string]$AdminUsername = $env:APP_ADMIN_USERNAME,
    [string]$AdminPasswordHash = $env:APP_ADMIN_PASSWORD_HASH,
    [string]$AdminDocument = $env:APP_ADMIN_DOCUMENT,
    [string]$AdminFirstName = $env:APP_ADMIN_FIRST_NAME,
    [string]$AdminLastName = $env:APP_ADMIN_LAST_NAME,
    [string]$AdminPhone = $env:APP_ADMIN_PHONE,
    [string]$AdminEmail = $env:APP_ADMIN_EMAIL,
    [string]$AdminAddress = $env:APP_ADMIN_ADDRESS
)

if (Test-Path -LiteralPath $EnvFile) {
    Get-Content -LiteralPath $EnvFile | ForEach-Object {
        $line = $_.Trim()
        if ($line -and -not $line.StartsWith('#')) {
            $name, $value = $line -split '=', 2
            if ($name) {
                $normalizedValue = $value.Trim()
                if (($normalizedValue.StartsWith("'") -and $normalizedValue.EndsWith("'")) -or
                    ($normalizedValue.StartsWith('"') -and $normalizedValue.EndsWith('"'))) {
                    $normalizedValue = $normalizedValue.Substring(1, $normalizedValue.Length - 2)
                }
                [Environment]::SetEnvironmentVariable($name.Trim(), $normalizedValue, 'Process')
            }
        }
    }
}

$DatabaseName = if ($DatabaseName) { $DatabaseName } else { $env:APP_DATABASE_NAME }
$DatabaseUser = if ($DatabaseUser) { $DatabaseUser } else { $env:POSTGRES_USER }
$AdminUsername = if ($AdminUsername) { $AdminUsername } else { $env:APP_ADMIN_USERNAME }
$AdminPasswordHash = if ($AdminPasswordHash) { $AdminPasswordHash } else { $env:APP_ADMIN_PASSWORD_HASH }
$AdminDocument = if ($AdminDocument) { $AdminDocument } else { $env:APP_ADMIN_DOCUMENT }
$AdminFirstName = if ($AdminFirstName) { $AdminFirstName } else { $env:APP_ADMIN_FIRST_NAME }
$AdminLastName = if ($AdminLastName) { $AdminLastName } else { $env:APP_ADMIN_LAST_NAME }
$AdminPhone = if ($AdminPhone) { $AdminPhone } else { $env:APP_ADMIN_PHONE }
$AdminEmail = if ($AdminEmail) { $AdminEmail } else { $env:APP_ADMIN_EMAIL }
$AdminAddress = if ($AdminAddress) { $AdminAddress } else { $env:APP_ADMIN_ADDRESS }

if ([string]::IsNullOrWhiteSpace($DatabaseUser)) {
    throw "DatabaseUser is required. Pass -DatabaseUser or set POSTGRES_USER."
}

if ([string]::IsNullOrWhiteSpace($DatabaseName)) {
    throw "DatabaseName is required. Pass -DatabaseName or set APP_DATABASE_NAME."
}

if ([string]::IsNullOrWhiteSpace($AdminPasswordHash)) {
    throw "AdminPasswordHash is required. Pass a BCrypt hash or set APP_ADMIN_PASSWORD_HASH."
}

$requiredAdminValues = @{
    AdminUsername = $AdminUsername
    AdminDocument = $AdminDocument
    AdminFirstName = $AdminFirstName
    AdminLastName = $AdminLastName
    AdminPhone = $AdminPhone
    AdminEmail = $AdminEmail
    AdminAddress = $AdminAddress
}

foreach ($item in $requiredAdminValues.GetEnumerator()) {
    if ([string]::IsNullOrWhiteSpace($item.Value)) {
        throw "$($item.Key) is required. Set the corresponding APP_ADMIN_* environment variable."
    }
}

$resolvedSqlFile = Resolve-Path -LiteralPath $SqlFile
Get-Content -LiteralPath $resolvedSqlFile -Raw | docker exec -i $ContainerName psql `
    -U $DatabaseUser `
    -d $DatabaseName `
    -v admin_username="$AdminUsername" `
    -v admin_password_hash="$AdminPasswordHash" `
    -v admin_document="$AdminDocument" `
    -v admin_first_name="$AdminFirstName" `
    -v admin_last_name="$AdminLastName" `
    -v admin_phone="$AdminPhone" `
    -v admin_email="$AdminEmail" `
    -v admin_address="$AdminAddress"
