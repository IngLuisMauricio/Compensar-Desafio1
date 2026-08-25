param(
    [string]$ContainerName = "Compensar-Desafio1-db",
    [string]$DatabaseName = "users_db",
    [string]$DatabaseUser = "root",
    [string]$SqlFile = ".\deployment\database\user_manager_db\02_create_admin_user.sql"
)

$resolvedSqlFile = Resolve-Path -LiteralPath $SqlFile
Get-Content -LiteralPath $resolvedSqlFile -Raw | docker exec -i $ContainerName psql -U $DatabaseUser -d $DatabaseName
