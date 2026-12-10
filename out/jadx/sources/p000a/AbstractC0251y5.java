package p000a;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p000a.AbstractC0102j6;
import p000a.AbstractC0251y5;

/* JADX INFO: renamed from: a.y5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0251y5<K extends AbstractC0102j6<T>, T> extends RecyclerView.Adapter<K> {

    /* JADX INFO: renamed from: j */
    public final Function1 f1312j;

    /* JADX INFO: renamed from: k */
    public ArrayList f1313k;

    public /* synthetic */ AbstractC0251y5() {
        this(0);
    }

    public AbstractC0251y5(int i3) {
        this.f1312j = null;
        this.f1313k = new ArrayList();
    }

    /* JADX INFO: renamed from: i */
    public static final void m154i(AbstractC0251y5 this$0, int i3, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Function1 function1 = this$0.f1312j;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i3));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f1313k.size();
    }

    /* JADX INFO: renamed from: h */
    public final void m155h(AbstractC0102j6 holder, final int i3) {
        Intrinsics.m151744j(holder, "holder");
        holder.mo106f(this.f1313k.get(i3));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: b.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC0251y5.m154i(this.f49649b, i3, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
        AbstractC0102j6 holder = (AbstractC0102j6) viewHolder;
        Intrinsics.m151744j(holder, "holder");
        m155h(holder, i3);
    }
}
