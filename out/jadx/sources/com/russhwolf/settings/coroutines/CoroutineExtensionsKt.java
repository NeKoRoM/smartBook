package com.russhwolf.settings.coroutines;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.russhwolf.settings.ObservableSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u001a)\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0017\u001a#\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u0017\u001a#\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u0017\u001a#\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\u0017\u001a#\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, m150671d2 = {"Lcom/russhwolf/settings/ObservableSettings;", "", C14170v8.h.f104159W, "", "defaultValue", "Lkotlinx/coroutines/flow/Flow;", "g", "(Lcom/russhwolf/settings/ObservableSettings;Ljava/lang/String;I)Lkotlinx/coroutines/flow/Flow;", "", "i", "(Lcom/russhwolf/settings/ObservableSettings;Ljava/lang/String;J)Lkotlinx/coroutines/flow/Flow;", CampaignEx.JSON_KEY_AD_K, "(Lcom/russhwolf/settings/ObservableSettings;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "", "e", "(Lcom/russhwolf/settings/ObservableSettings;Ljava/lang/String;F)Lkotlinx/coroutines/flow/Flow;", "", "c", "(Lcom/russhwolf/settings/ObservableSettings;Ljava/lang/String;D)Lkotlinx/coroutines/flow/Flow;", "", "a", "(Lcom/russhwolf/settings/ObservableSettings;Ljava/lang/String;Z)Lkotlinx/coroutines/flow/Flow;", "h", "(Lcom/russhwolf/settings/ObservableSettings;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "j", "l", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "multiplatform-settings-coroutines_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CoroutineExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final Flow m119405a(ObservableSettings observableSettings, String key, boolean z2) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new CoroutineExtensionsKt$getBooleanFlow$$inlined$createFlow$1(observableSettings, key, Boolean.valueOf(z2), null));
    }

    /* JADX INFO: renamed from: b */
    public static final Flow m119406b(ObservableSettings observableSettings, String key) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new C18363x7370ffaa(observableSettings, key, null, null));
    }

    /* JADX INFO: renamed from: c */
    public static final Flow m119407c(ObservableSettings observableSettings, String key, double d3) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1(observableSettings, key, Double.valueOf(d3), null));
    }

    /* JADX INFO: renamed from: d */
    public static final Flow m119408d(ObservableSettings observableSettings, String key) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new C18366x9a3b5c81(observableSettings, key, null, null));
    }

    /* JADX INFO: renamed from: e */
    public static final Flow m119409e(ObservableSettings observableSettings, String key, float f3) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new CoroutineExtensionsKt$getFloatFlow$$inlined$createFlow$1(observableSettings, key, Float.valueOf(f3), null));
    }

    /* JADX INFO: renamed from: f */
    public static final Flow m119410f(ObservableSettings observableSettings, String key) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new C18369x8b43741e(observableSettings, key, null, null));
    }

    /* JADX INFO: renamed from: g */
    public static final Flow m119411g(ObservableSettings observableSettings, String key, int i3) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1(observableSettings, key, Integer.valueOf(i3), null));
    }

    /* JADX INFO: renamed from: h */
    public static final Flow m119412h(ObservableSettings observableSettings, String key) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new C18372xec332cf1(observableSettings, key, null, null));
    }

    /* JADX INFO: renamed from: i */
    public static final Flow m119413i(ObservableSettings observableSettings, String key, long j3) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new CoroutineExtensionsKt$getLongFlow$$inlined$createFlow$1(observableSettings, key, Long.valueOf(j3), null));
    }

    /* JADX INFO: renamed from: j */
    public static final Flow m119414j(ObservableSettings observableSettings, String key) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new C18375xd99515ec(observableSettings, key, null, null));
    }

    /* JADX INFO: renamed from: k */
    public static final Flow m119415k(ObservableSettings observableSettings, String key, String defaultValue) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        return FlowKt.m159105f(new CoroutineExtensionsKt$getStringFlow$$inlined$createFlow$1(observableSettings, key, defaultValue, null));
    }

    /* JADX INFO: renamed from: l */
    public static final Flow m119416l(ObservableSettings observableSettings, String key) {
        Intrinsics.m151744j(observableSettings, "<this>");
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159105f(new C18378xa17000c1(observableSettings, key, null, null));
    }
}
