param(
    [string]$ContainerName = "Compensar-Desafio1-db",
    [string]$DatabaseName = $env:APP_DATABASE_NAME,
    [string]$DatabaseUser = $env:POSTGRES_USER,
    [string]$SqlFile = ".\deployment\database\user_manager_db\02_create_admin_user.sql",
    [string]$AdminUsername = "admin",
    [string]$AdminPasswordHash = '$2a$10$x76epPJd4.UKCSUQLRiZrO7LOv0QaVV8N2OqHAh9n2Cyx/oyt1Bh2',
    [int]$AdminDocument = 999999999,
    [string]$AdminFirstName = "Admin",
    [string]$AdminLastName = "Compensar",
    [int]$AdminPhone = 300000000,
    [string]$AdminEmail = "admin@compensar.local",
    [string]$AdminAddress = "Compensar"
)

if ([string]::IsNullOrWhiteSpace($DatabaseUser)) {
    throw "DatabaseUser is required. Pass -DatabaseUser or set POSTGRES_USER."
}

if ([string]::IsNullOrWhiteSpace($DatabaseName)) {
    throw "DatabaseName is required. Pass -DatabaseName or set APP_DATABASE_NAME."
}

if ([string]::IsNullOrWhiteSpace($AdminPasswordHash)) {
    throw "AdminPasswordHash is required. Pass a BCrypt hash or set ADMIN_PASSWORD_HASH."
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
