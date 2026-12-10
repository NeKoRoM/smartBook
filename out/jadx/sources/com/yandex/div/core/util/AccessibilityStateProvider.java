package com.yandex.div.core.util;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivScope;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/util/AccessibilityStateProvider;", "", "", "a11yConfigurationEnabled", "<init>", "(Z)V", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;)Z", "Z", "getA11yConfigurationEnabled", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
public final class AccessibilityStateProvider {

    /* JADX INFO: renamed from: b */
    private static final Companion f132379b = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static Boolean f132380c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean a11yConfigurationEnabled;

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/div/core/util/AccessibilityStateProvider$Companion;", "", "<init>", "()V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AccessibilityStateProvider(boolean z2) {
        this.a11yConfigurationEnabled = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m120716a(Context context) {
        Intrinsics.m151744j(context, "context");
        boolean z2 = false;
        if (!this.a11yConfigurationEnabled) {
            return false;
        }
        Boolean bool = f132380c;
        if (bool != null) {
            Intrinsics.m151741g(bool);
            return bool.booleanValue();
        }
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            z2 = true;
        }
        f132380c = Boolean.valueOf(z2);
        return z2;
    }
}
