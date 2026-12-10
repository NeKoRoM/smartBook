package app.cash.sqldelight;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000fB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u0010"}, m150671d2 = {"Lapp/cash/sqldelight/Query;", "", "RowType", "Lapp/cash/sqldelight/ExecutableQuery;", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "Listener", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class Query<RowType> extends ExecutableQuery<RowType> {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lapp/cash/sqldelight/Query$Listener;", "", "", "a", "()V", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo42589a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Query(Function1 mapper) {
        super(mapper);
        Intrinsics.m151744j(mapper, "mapper");
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo42587f(Listener listener);

    /* JADX INFO: renamed from: g */
    public abstract void mo42588g(Listener listener);
}
