package com.arkivanov.essenty.lifecycle;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/lifecycle/Lifecycle;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/lifecycle/Lifecycle;)Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle$State;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "c", "(Landroidx/lifecycle/Lifecycle$State;)Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "lifecycle_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class AndroidExtKt {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61772a;

        static {
            int[] iArr = new int[androidx.lifecycle.Lifecycle.State.values().length];
            try {
                iArr[androidx.lifecycle.Lifecycle.State.DESTROYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.Lifecycle.State.INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.lifecycle.Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.lifecycle.Lifecycle.State.STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[androidx.lifecycle.Lifecycle.State.RESUMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f61772a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Lifecycle m55121b(androidx.p504lifecycle.Lifecycle lifecycle) {
        Intrinsics.m151744j(lifecycle, "<this>");
        return new EssentyLifecycleInterop(lifecycle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Lifecycle.State m55122c(androidx.lifecycle.Lifecycle.State state) {
        int i3 = WhenMappings.f61772a[state.ordinal()];
        if (i3 == 1) {
            return Lifecycle.State.DESTROYED;
        }
        if (i3 == 2) {
            return Lifecycle.State.INITIALIZED;
        }
        if (i3 == 3) {
            return Lifecycle.State.CREATED;
        }
        if (i3 == 4) {
            return Lifecycle.State.STARTED;
        }
        if (i3 == 5) {
            return Lifecycle.State.RESUMED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
