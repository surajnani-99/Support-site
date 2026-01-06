package com.pa.audit.service;

import com.pa.audit.domain.AuditAppDomain;
import com.pa.audit.exceptions.AuditException;

public interface AuditService {

	boolean createAudit(AuditAppDomain auditDetails) throws AuditException;

}
