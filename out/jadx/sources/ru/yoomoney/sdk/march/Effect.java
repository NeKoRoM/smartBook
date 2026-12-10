package ru.yoomoney.sdk.march;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/march/Effect;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "()V", "Cancel", "Input", "Output", "Lru/yoomoney/sdk/march/Effect$Cancel;", "Lru/yoomoney/sdk/march/Effect$Input;", "Lru/yoomoney/sdk/march/Effect$Output;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class Effect<T> {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/march/Effect$Cancel;", "Lru/yoomoney/sdk/march/Effect;", "", "", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", C14170v8.h.f104159W, "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Cancel extends Effect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Object key;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getKey() {
            return this.key;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/march/Effect$Input;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lru/yoomoney/sdk/march/Effect;", "()V", "Fun", "Sub", "Lru/yoomoney/sdk/march/Effect$Input$Fun;", "Lru/yoomoney/sdk/march/Effect$Input$Sub;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Input<T> extends Effect<T> {

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B(\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR0\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00038\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/march/Effect$Input$Fun;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lru/yoomoney/sdk/march/Effect$Input;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "func", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Fun<T> extends Input<T> {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Function1 func;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Fun(Function1 func) {
                super(null);
                Intrinsics.m151744j(func, "func");
                this.func = func;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Function1 getFunc() {
                return this.func;
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u0004\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/march/Effect$Input$Sub;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lru/yoomoney/sdk/march/Effect$Input;", "", "a", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", C14170v8.h.f104159W, "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/Flow;", "()Lkotlinx/coroutines/flow/Flow;", "flow", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Sub<T> extends Input<T> {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Object key;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final Flow flow;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Flow getFlow() {
                return this.flow;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Object getKey() {
                return this.key;
            }
        }

        private Input() {
            super(null);
        }

        public /* synthetic */ Input(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B(\u0012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR0\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00038\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/march/Effect$Output;", "Lru/yoomoney/sdk/march/Effect;", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "func", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Output extends Effect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Function1 func;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Output(Function1 func) {
            super(null);
            Intrinsics.m151744j(func, "func");
            this.func = func;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Function1 getFunc() {
            return this.func;
        }
    }

    private Effect() {
    }

    public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
