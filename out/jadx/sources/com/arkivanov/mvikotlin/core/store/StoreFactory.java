package com.arkivanov.mvikotlin.core.store;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0016JÅ\u0001\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0013\"\b\b\u0000\u0010\u0002*\u00020\u0001\"\b\b\u0001\u0010\u0003*\u00020\u0001\"\b\b\u0002\u0010\u0004*\u00020\u0001\"\b\b\u0003\u0010\u0005*\u00020\u0001\"\b\b\u0004\u0010\u0006*\u00020\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f2*\u0010\u0010\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00040\u000f0\u000e2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00020\u0011H'¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "", "Intent", "Action", "Message", "State", "Label", "", "name", "", "autoInit", "initialState", "Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;", "bootstrapper", "Lkotlin/Function0;", "Lcom/arkivanov/mvikotlin/core/store/Executor;", "executorFactory", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "reducer", "Lcom/arkivanov/mvikotlin/core/store/Store;", "a", "(Ljava/lang/String;ZLjava/lang/Object;Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;Lkotlin/jvm/functions/Function0;Lcom/arkivanov/mvikotlin/core/store/Reducer;)Lcom/arkivanov/mvikotlin/core/store/Store;", "Companion", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface StoreFactory {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/store/StoreFactory$Companion;", "", "<init>", "()V", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "bypassReducer", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f61878a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Reducer bypassReducer = new Reducer() { // from class: com.arkivanov.mvikotlin.core.store.a
            @Override // com.arkivanov.mvikotlin.core.store.Reducer
            /* JADX INFO: renamed from: a */
            public final Object mo55244a(Object obj, Object obj2) {
                return StoreFactory.Companion.m55251c(obj, obj2);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Object m55251c(Object Reducer, Object it) {
            Intrinsics.m151744j(Reducer, "$this$Reducer");
            Intrinsics.m151744j(it, "it");
            return Reducer;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Store m55252a(StoreFactory storeFactory, String str, boolean z2, Object obj, Bootstrapper bootstrapper, Function0 function0, Reducer reducer, int i3, Object obj2) {
            Reducer reducer2;
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            String str2 = (i3 & 1) != 0 ? null : str;
            boolean z3 = (i3 & 2) != 0 ? true : z2;
            Bootstrapper bootstrapper2 = (i3 & 8) != 0 ? null : bootstrapper;
            if ((i3 & 32) != 0) {
                Reducer reducer3 = Companion.bypassReducer;
                Intrinsics.m151742h(reducer3, "null cannot be cast to non-null type com.arkivanov.mvikotlin.core.store.Reducer<State of com.arkivanov.mvikotlin.core.store.StoreFactory.create, kotlin.Any>");
                reducer2 = reducer3;
            } else {
                reducer2 = reducer;
            }
            return storeFactory.mo55248a(str2, z3, obj, bootstrapper2, function0, reducer2);
        }
    }

    /* JADX INFO: renamed from: a */
    Store mo55248a(String name, boolean autoInit, Object initialState, Bootstrapper bootstrapper, Function0 executorFactory, Reducer reducer);
}
