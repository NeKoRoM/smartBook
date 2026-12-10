package ru.yoomoney.sdk.march;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u0010*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003:\u0002\u0011\u0012B#\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/march/Out;", "STATE", "INPUT", "", "state", "", "Lru/yoomoney/sdk/march/Effect;", "sources", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "a", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "Ljava/util/List;", "()Ljava/util/List;", "c", "Builder", "Companion", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Out<STATE, INPUT> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List sources;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B%\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/march/Out$Builder;", "STATE", "INPUT", "", "state", "", "Lru/yoomoney/sdk/march/Effect;", "sources", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "Lru/yoomoney/sdk/march/Out;", "a", "()Lru/yoomoney/sdk/march/Out;", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Builder<STATE, INPUT> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Object state;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List sources;

        public Builder(Object obj, List sources) {
            Intrinsics.m151744j(sources, "sources");
            this.state = obj;
            this.sources = sources;
        }

        public /* synthetic */ Builder(Object obj, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i3 & 2) != 0 ? new ArrayList() : list);
        }

        /* JADX INFO: renamed from: a */
        public final Out m167259a() {
            return new Out(this.state, this.sources);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getSources() {
            return this.sources;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Object getState() {
            return this.state;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\f\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u00052\u0006\u0010\u0006\u001a\u00028\u00022#\u0010\u000b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJN\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\f\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u00052\u0006\u0010\u0006\u001a\u00028\u00022\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/march/Out$Companion;", "", "<init>", "()V", "STATE", "INPUT", "state", "Lkotlin/Function1;", "Lru/yoomoney/sdk/march/Out$Builder;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Lru/yoomoney/sdk/march/Out;", "a", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lru/yoomoney/sdk/march/Out;", "Lkotlin/coroutines/Continuation;", "source", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final Out m167262a(Object state, Function1 builder) {
            Intrinsics.m151744j(builder, "builder");
            Builder builder2 = new Builder(state, null, 2, 0 == true ? 1 : 0);
            builder.invoke(builder2);
            return builder2.m167259a();
        }

        /* JADX INFO: renamed from: b */
        public final Out m167263b(Object state, Function1 source) {
            Intrinsics.m151744j(source, "source");
            return new Out(state, CollectionsKt.m151033e(new Effect.Input.Fun(source)));
        }
    }

    public Out(Object obj, List sources) {
        Intrinsics.m151744j(sources, "sources");
        this.state = obj;
        this.sources = sources;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getSources() {
        return this.sources;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Object getState() {
        return this.state;
    }
}
