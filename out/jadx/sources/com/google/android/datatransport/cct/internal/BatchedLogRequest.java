package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@AutoValue
@Encodable
public abstract class BatchedLogRequest {
    /* JADX INFO: renamed from: a */
    public static BatchedLogRequest m66717a(List list) {
        return new AutoValue_BatchedLogRequest(list);
    }

    /* JADX INFO: renamed from: b */
    public static DataEncoder m66718b() {
        return new JsonDataEncoderBuilder().m84971i(AutoBatchedLogRequestEncoder.f72764a).m84972j(true).m84970h();
    }

    /* JADX INFO: renamed from: c */
    public abstract List mo66655c();
}
