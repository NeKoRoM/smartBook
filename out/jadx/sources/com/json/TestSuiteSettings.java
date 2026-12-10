package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.dt, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0015\u0010\u0003\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u0005\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/dt;", "", "", "a", "controllerUrl", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "(Ljava/lang/String;)V", "<init>", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class TestSuiteSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    private String controllerUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public TestSuiteSettings() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public TestSuiteSettings(@Nullable String str) {
        this.controllerUrl = str;
    }

    public /* synthetic */ TestSuiteSettings(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ TestSuiteSettings m94330a(TestSuiteSettings testSuiteSettings, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = testSuiteSettings.controllerUrl;
        }
        return testSuiteSettings.m94331a(str);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final TestSuiteSettings m94331a(@Nullable String controllerUrl) {
        return new TestSuiteSettings(controllerUrl);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getControllerUrl() {
        return this.controllerUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m94333b() {
        return this.controllerUrl;
    }

    /* JADX INFO: renamed from: b */
    public final void m94334b(@Nullable String str) {
        this.controllerUrl = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TestSuiteSettings) && Intrinsics.m151739e(this.controllerUrl, ((TestSuiteSettings) other).controllerUrl);
    }

    public int hashCode() {
        String str = this.controllerUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "TestSuiteSettings(controllerUrl=" + this.controllerUrl + ')';
    }
}
