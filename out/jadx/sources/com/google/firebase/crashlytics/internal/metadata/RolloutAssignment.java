package com.google.firebase.crashlytics.internal.metadata;

import com.google.auto.value.AutoValue;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
@Encodable
public abstract class RolloutAssignment {

    /* JADX INFO: renamed from: a */
    public static final DataEncoder f89377a = new JsonDataEncoderBuilder().m84971i(AutoRolloutAssignmentEncoder.f89331a).m84970h();

    /* JADX INFO: renamed from: a */
    static RolloutAssignment m83107a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return m83108b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    /* JADX INFO: renamed from: b */
    public static RolloutAssignment m83108b(String str, String str2, String str3, String str4, long j3) {
        return new AutoValue_RolloutAssignment(str, str2, m83109i(str3), str4, j3);
    }

    /* JADX INFO: renamed from: i */
    private static String m83109i(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo83036c();

    /* JADX INFO: renamed from: d */
    public abstract String mo83037d();

    /* JADX INFO: renamed from: e */
    public abstract String mo83038e();

    /* JADX INFO: renamed from: f */
    public abstract long mo83039f();

    /* JADX INFO: renamed from: g */
    public abstract String mo83040g();

    /* JADX INFO: renamed from: h */
    public CrashlyticsReport.Session.Event.RolloutAssignment m83110h() {
        return CrashlyticsReport.Session.Event.RolloutAssignment.m83488a().mo83410d(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.m83489a().mo83416c(mo83040g()).mo83415b(mo83038e()).mo83414a()).mo83408b(mo83036c()).mo83409c(mo83037d()).mo83411e(mo83039f()).mo83407a();
    }
}
