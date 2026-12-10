package ru.yoomoney.sdk.march;

import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001aS\u0010\u0007\u001a\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aX\u0010\n\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0004\u0012\u00028\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u0000*\u00028\u00002\u0006\u0010\t\u001a\u00028\u0002H\u0086\u0004¢\u0006\u0004\b\n\u0010\u000b\u001ad\u0010\r\u001a\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u0000*\u00028\u00002\u0010\u0010\f\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u0006H\u0086\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"", "STATE", "ACTION", "EFFECT", "state", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "a", "(Ljava/lang/Object;)Lkotlin/Triple;", "effect", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Triple;", InterfaceC14040f.b.f103172g, "c", "(Ljava/lang/Object;Lru/yoomoney/sdk/march/Command;)Lkotlin/Triple;", "march_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TripleBuildersKt {
    /* JADX INFO: renamed from: a */
    public static final Triple m167276a(Object state) {
        Intrinsics.m151744j(state, "state");
        return new Triple(state, null, null);
    }

    /* JADX INFO: renamed from: b */
    public static final Triple m167277b(Object obj, Object effect) {
        Intrinsics.m151744j(obj, "<this>");
        Intrinsics.m151744j(effect, "effect");
        return new Triple(obj, null, effect);
    }

    /* JADX INFO: renamed from: c */
    public static final Triple m167278c(Object obj, Command command) {
        Intrinsics.m151744j(obj, "<this>");
        Intrinsics.m151744j(command, "command");
        return new Triple(obj, command, null);
    }
}
