package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.yandex.mobile.ads.C21220R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class k50 extends ListAdapter<n60, r60> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s60 f154399a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final f50 f154400b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final CoroutineScope f154401c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final LinkedHashMap f154402d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private ViewOnAttachStateChangeListenerC21905a f154403e;

    /* JADX INFO: renamed from: f */
    private boolean f154404f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k50$a */
    @SourceDebugExtension
    private final class ViewOnAttachStateChangeListenerC21905a implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC21905a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            Intrinsics.m151744j(view, "view");
            Map map = k50.this.f154402d;
            k50 k50Var = k50.this;
            for (Map.Entry entry : map.entrySet()) {
                k50.access$bindHolder(k50Var, (r60) entry.getKey(), ((Number) entry.getValue()).intValue());
            }
            k50.this.m137929c();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View v2) {
            Intrinsics.m151744j(v2, "v");
            k50.access$unregisterTrackers(k50.this);
            Set setKeySet = k50.this.f154402d.keySet();
            k50 k50Var = k50.this;
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                k50.access$unbindHolder(k50Var, (r60) it.next());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k50(@NotNull s60 feedViewModel, @NotNull f50 feedAdItemVisibilityTracker) {
        super(new o60());
        Intrinsics.m151744j(feedViewModel, "feedViewModel");
        Intrinsics.m151744j(feedAdItemVisibilityTracker, "feedAdItemVisibilityTracker");
        this.f154399a = feedViewModel;
        this.f154400b = feedAdItemVisibilityTracker;
        this.f154401c = CoroutineScopeKt.m158407a(Dispatchers.m158455c().plus(SupervisorKt.m158647b(null, 1, null)));
        this.f154402d = new LinkedHashMap();
    }

    public /* synthetic */ k50(s60 s60Var, f50 f50Var, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(s60Var, (i3 & 2) != 0 ? new f50() : f50Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137928a(k50 this$0, int i3) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.f154399a.m140649a(i3);
    }

    public static final void access$bindHolder(k50 k50Var, r60 r60Var, int i3) {
        n60 n60Var = k50Var.getCurrentList().get(i3);
        if ((r60Var instanceof h60) && (n60Var instanceof s50)) {
            ((h60) r60Var).m136907a((s50) n60Var);
        }
    }

    public static final void access$unbindHolder(k50 k50Var, r60 r60Var) {
        k50Var.getClass();
        h60 h60Var = r60Var instanceof h60 ? (h60) r60Var : null;
        if (h60Var != null) {
            h60Var.m136906a();
        }
    }

    public static final void access$unregisterTrackers(k50 k50Var) {
        k50Var.f154400b.m136087a();
        CoroutineScopeKt.m158412f(k50Var.f154401c, null, 1, null);
        k50Var.f154404f = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m137929c() {
        if (this.f154404f) {
            return;
        }
        this.f154404f = true;
        this.f154400b.m136090a(new e50() { // from class: com.yandex.mobile.ads.impl.hm2
            @Override // com.yandex.mobile.ads.impl.e50
            /* JADX INFO: renamed from: a */
            public final void mo135695a(int i3) {
                k50.m137928a(this.f153265a, i3);
            }
        });
        BuildersKt__Builders_commonKt.m158294d(this.f154401c, null, null, new l50(this, null), 3, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected abstract InterfaceC21624fr mo133656a();

    @NotNull
    /* JADX INFO: renamed from: b */
    protected abstract s62 mo133657b();

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i3) {
        return Intrinsics.m151739e(getCurrentList().get(i3), m60.f155393a) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.m151744j(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        ViewOnAttachStateChangeListenerC21905a viewOnAttachStateChangeListenerC21905a = this.f154403e;
        if (viewOnAttachStateChangeListenerC21905a == null) {
            viewOnAttachStateChangeListenerC21905a = new ViewOnAttachStateChangeListenerC21905a();
        }
        this.f154403e = viewOnAttachStateChangeListenerC21905a;
        recyclerView.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC21905a);
        recyclerView.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC21905a);
        if (this.f154399a.m140653d().get() < 0) {
            this.f154399a.m140654f();
        }
        m137929c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull r60 holder, int i3) {
        Intrinsics.m151744j(holder, "holder");
        this.f154402d.put(holder, Integer.valueOf(i3));
        n60 n60Var = getCurrentList().get(i3);
        if ((holder instanceof h60) && (n60Var instanceof s50)) {
            ((h60) holder).m136907a((s50) n60Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public r60 onCreateViewHolder(@NotNull ViewGroup parent, int i3) {
        Intrinsics.m151744j(parent, "parent");
        Context context = parent.getContext();
        if (i3 != 0) {
            View viewInflate = LayoutInflater.from(context).inflate(C21220R.layout.monetization_ads_feed_progressbar, parent, false);
            Intrinsics.m151741g(viewInflate);
            return new k60(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(C21220R.layout.monetization_ads_feed_item, parent, false);
        Intrinsics.m151742h(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate2;
        C21645g3 c21645g3M140648a = this.f154399a.m140648a();
        InterfaceC21624fr interfaceC21624frMo133656a = mo133656a();
        s62 s62VarMo133657b = mo133657b();
        return new h60(c21645g3M140648a, viewGroup, interfaceC21624frMo133656a, s62VarMo133657b, new u50(c21645g3M140648a, viewGroup, interfaceC21624frMo133656a, s62VarMo133657b));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.m151744j(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        ViewOnAttachStateChangeListenerC21905a viewOnAttachStateChangeListenerC21905a = this.f154403e;
        if (viewOnAttachStateChangeListenerC21905a != null) {
            recyclerView.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC21905a);
        }
        this.f154400b.m136087a();
        CoroutineScopeKt.m158412f(this.f154401c, null, 1, null);
        this.f154404f = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NotNull r60 holder) {
        Intrinsics.m151744j(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int bindingAdapterPosition = holder.getBindingAdapterPosition();
        if (holder instanceof h60) {
            View itemView = holder.itemView;
            Intrinsics.m151743i(itemView, "itemView");
            this.f154400b.m136089a(itemView, bindingAdapterPosition);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NotNull r60 holder) {
        Intrinsics.m151744j(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        f50 f50Var = this.f154400b;
        View itemView = holder.itemView;
        Intrinsics.m151743i(itemView, "itemView");
        f50Var.m136088a(itemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NotNull r60 holder) {
        Intrinsics.m151744j(holder, "holder");
        super.onViewRecycled(holder);
        this.f154402d.remove(holder);
        h60 h60Var = holder instanceof h60 ? (h60) holder : null;
        if (h60Var != null) {
            h60Var.m136906a();
        }
    }
}
