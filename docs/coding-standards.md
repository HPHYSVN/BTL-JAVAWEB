# Coding Standards

## Backend
- Moi service tuan thu package: controller, service, repository, entity, dto, mapper, exception, config.
- Moi API tra loi loi theo structure: code, message, traceId.
- Cac route nghiep vu dat duoi /api/<domain>.
- Bat buoc co endpoint /internal/health.

## Frontend
- UI layer khong goi fetch truc tiep.
- Moi request qua `frontend/api/httpClient.js`.
- Tach ro pages/components/utils de de migrate sang React.

## Git flow
- Nhanh theo feature branch: feature/<domain>-<task>
- Moi PR phai co test plan va screenshot neu co thay doi UI.
