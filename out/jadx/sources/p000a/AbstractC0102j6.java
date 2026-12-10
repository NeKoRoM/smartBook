package p000a;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.j6 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0102j6<T> extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l */
    public final ViewBinding f568l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0102j6(ViewBinding itemViewBinding) {
        super(itemViewBinding.getRoot());
        Intrinsics.m151744j(itemViewBinding, "itemViewBinding");
        this.f568l = itemViewBinding;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo106f(Object obj);
}
