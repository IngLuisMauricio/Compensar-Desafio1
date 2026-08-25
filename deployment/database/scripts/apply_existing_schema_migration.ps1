param(
    [string]$ContainerName = "Compensar-Desafio1-db",
    [string]$DatabaseName = $env:APP_DATABASE_NAME,
    [string]$DatabaseUser = $env:POSTGRES_USER,
    [string]$SqlFile = ".\deployment\database\user_manager_db\03_migrate_existing_schema.sql",
    [string]$DefaultStartHour = $env:DEFAULT_WORKDAY_START_HOUR,
    [string]$DefaultEndHour = $env:DEFAULT_WORKDAY_END_HOUR,
    [string]$DefaultWorkDays = $env:DEFAULT_WORKDAY_DAYS
)

if ([string]::IsNullOrWhiteSpace($DatabaseUser)) {
    throw "DatabaseUser is required. Pass -DatabaseUser or set POSTGRES_USER."
}

if ([string]::IsNullOrWhiteSpace($DatabaseName)) {
    throw "DatabaseName is required. Pass -DatabaseName or set APP_DATABASE_NAME."
}

if ([string]::IsNullOrWhiteSpace($DefaultStartHour)) {
    throw "DefaultStartHour is required. Pass -DefaultStartHour or set DEFAULT_WORKDAY_START_HOUR."
}

if ([string]::IsNullOrWhiteSpace($DefaultEndHour)) {
    throw "DefaultEndHour is required. Pass -DefaultEndHour or set DEFAULT_WORKDAY_END_HOUR."
}

if ([string]::IsNullOrWhiteSpace($DefaultWorkDays)) {
    throw "DefaultWorkDays is required. Pass -DefaultWorkDays or set DEFAULT_WORKDAY_DAYS."
}

$resolvedSqlFile = Resolve-Path -LiteralPath $SqlFile
Get-Content -LiteralPath $resolvedSqlFile -Raw | docker exec -i $ContainerName psql `
    -U $DatabaseUser `
    -d $DatabaseName `
    -v ON_ERROR_STOP=1 `
    -v default_start_hour="$DefaultStartHour" `
    -v default_end_hour="$DefaultEndHour" `
    -v default_work_days="$DefaultWorkDays"
