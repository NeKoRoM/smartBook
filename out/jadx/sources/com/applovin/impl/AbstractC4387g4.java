package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.g4 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC4387g4 {
    /* JADX INFO: renamed from: a */
    public static List m48197a(C5018j c5018j) {
        if (!c5018j.m52087u().m48437j()) {
            return null;
        }
        boolean zM52082r0 = c5018j.m52082r0();
        Boolean bool = (Boolean) c5018j.m52029a(C5171uj.f59660o, Boolean.FALSE);
        if (!zM52082r0 || bool.booleanValue()) {
            return m48198b(c5018j);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static List m48198b(C5018j c5018j) {
        return c5018j.m52087u().m48435h() != null ? AbstractC4746n4.m50209b(c5018j) : AbstractC4746n4.m50208a(c5018j);
    }

    /* JADX INFO: renamed from: c */
    public static List m48199c(C5018j c5018j) {
        if (c5018j.m52087u().m48437j()) {
            return AbstractC4746n4.m50210c(c5018j);
        }
        return null;
    }
}
