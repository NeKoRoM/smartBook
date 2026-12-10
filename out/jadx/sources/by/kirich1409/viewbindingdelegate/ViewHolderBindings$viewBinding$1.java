package by.kirich1409.viewbindingdelegate;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final /* synthetic */ class ViewHolderBindings$viewBinding$1 extends PropertyReference1Impl {

    /* JADX INFO: renamed from: b */
    public static final ViewHolderBindings$viewBinding$1 f49724b = new ViewHolderBindings$viewBinding$1();

    public ViewHolderBindings$viewBinding$1() {
        super(RecyclerView.ViewHolder.class, "itemView", "getItemView()Landroid/view/View;", 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return ((RecyclerView.ViewHolder) obj).itemView;
    }
}
