package com.compensar.usermanager.modules.basic_tables.presentation.controllers.mappers;

import com.compensar.usermanager.modules.basic_tables.domain.models.BasicRecord;
import com.compensar.usermanager.modules.basic_tables.domain.models.Workday;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.BasicRecordRequest;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.BasicRecordResponse;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.WorkdayRequest;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.WorkdayResponse;

public class BasicTablesPresentationMappers {

    private BasicTablesPresentationMappers() {
    }

    public static BasicRecord to_model_domain(BasicRecordRequest request) {
        return new BasicRecord(null, request.name());
    }

    public static Workday to_model_domain(WorkdayRequest request) {
        return new Workday(null, request.start_hour(), request.end_hour(), request.work_days());
    }

    public static BasicRecordResponse to_entity_response(BasicRecord model) {
        return new BasicRecordResponse(model.id(), model.name());
    }

    public static WorkdayResponse to_entity_response(Workday model) {
        return new WorkdayResponse(model.id(), model.start_hour(), model.end_hour(), model.work_days());
    }
}
