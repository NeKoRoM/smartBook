package androidx.core.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "run"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class ViewKt$doOnPreDraw$1 implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f36013b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ View f36014c;

    @Override // java.lang.Runnable
    public final void run() {
        this.f36013b.invoke(this.f36014c);
    }
}
