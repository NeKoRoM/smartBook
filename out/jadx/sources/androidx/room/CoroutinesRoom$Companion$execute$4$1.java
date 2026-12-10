package androidx.room;

import android.os.CancellationSignal;
import androidx.sqlite.p010db.SupportSQLiteCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m150671d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
final class CoroutinesRoom$Companion$execute$4$1 extends Lambda implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ CancellationSignal f47066g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Job f47067h;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.f175455a;
    }

    public final void invoke(Throwable th) {
        SupportSQLiteCompat.Api16Impl.m40710a(this.f47066g);
        Job.DefaultImpls.m158513a(this.f47067h, null, 1, null);
    }
}
