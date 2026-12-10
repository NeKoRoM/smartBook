package com.json;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.drive.DriveFile;
import com.json.mediationsdk.testSuite.TestSuiteActivity;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ps */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002Jo\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0011JG\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0003\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/ps;", "", "Lorg/json/JSONObject;", "a", "", "appKey", "sdkVersion", "bundleId", "appName", C14170v8.i.f104237W, "", C14170v8.i.f104243b0, "initResponse", "isRewardedVideoManual", "generalProperties", "adaptersVersions", "metaData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;ZLorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)Ljava/lang/String;", "Landroid/content/Context;", "context", "testSuiteControllerUrl", "", "(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13923ps {
    /* JADX INFO: renamed from: a */
    private final String m97533a(String appKey, String sdkVersion, String bundleId, String appName, String appVersion, Boolean consent, JSONObject initResponse, boolean isRewardedVideoManual, JSONObject generalProperties, JSONObject adaptersVersions, JSONObject metaData) {
        String string = new JSONObject(MapsKt.m151210o(TuplesKt.m150704a("deviceOS", C14170v8.f103965d), TuplesKt.m150704a("appKey", appKey), TuplesKt.m150704a("sdkVersion", sdkVersion), TuplesKt.m150704a("bundleId", bundleId), TuplesKt.m150704a("appName", appName), TuplesKt.m150704a(C14170v8.i.f104237W, appVersion), TuplesKt.m150704a("initResponse", initResponse), TuplesKt.m150704a("isRvManual", Boolean.valueOf(isRewardedVideoManual)), TuplesKt.m150704a("generalProperties", generalProperties), TuplesKt.m150704a("adaptersVersion", adaptersVersions), TuplesKt.m150704a("metaData", metaData), TuplesKt.m150704a("gdprConsent", consent))).toString();
        Intrinsics.m151743i(string, "JSONObject(\n            …ent))\n        .toString()");
        return string;
    }

    /* JADX INFO: renamed from: a */
    private final JSONObject m97534a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, List<String>> entry : C14338zs.f104944a.m99256d().entrySet()) {
            jSONObject.putOpt(entry.getKey(), new JSONArray((Collection) entry.getValue()));
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m97535a(@NotNull Context context, @NotNull String appKey, @NotNull JSONObject initResponse, @NotNull String sdkVersion, @NotNull String testSuiteControllerUrl, @Nullable Boolean consent, boolean isRewardedVideoManual) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(appKey, "appKey");
        Intrinsics.m151744j(initResponse, "initResponse");
        Intrinsics.m151744j(sdkVersion, "sdkVersion");
        Intrinsics.m151744j(testSuiteControllerUrl, "testSuiteControllerUrl");
        C14338zs c14338zs = C14338zs.f104944a;
        String strM97533a = m97533a(appKey, sdkVersion, c14338zs.m99254c(context), c14338zs.m99236a(context), c14338zs.m99249b(context), consent, initResponse, isRewardedVideoManual, c14338zs.m99250b(), c14338zs.m99255c(), m97534a());
        Intent intent = new Intent(context, (Class<?>) TestSuiteActivity.class);
        intent.setFlags(DriveFile.MODE_READ_WRITE);
        intent.putExtra(C13960qs.f102756a, strM97533a);
        intent.putExtra("controllerUrl", testSuiteControllerUrl);
        context.startActivity(intent);
    }
}
