package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yandex.mobile.ads.C21220R;
import com.yandex.mobile.ads.features.debugpanel.p357ui.IntegrationInspectorActivity;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sv */
/* JADX INFO: loaded from: classes2.dex */
public final class C22466sv {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21432cu f158504a;

    /* JADX INFO: renamed from: b */
    private final TextView f158505b;

    /* JADX INFO: renamed from: c */
    private final ProgressBar f158506c;

    public C22466sv(@NotNull IntegrationInspectorActivity activity, @NotNull final Function1<? super InterfaceC22211ov, Unit> onAction, @NotNull C22781xu imageLoader, @NotNull LinearLayoutManager layoutManager, @NotNull C21432cu debugPanelAdapter) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(onAction, "onAction");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(layoutManager, "layoutManager");
        Intrinsics.m151744j(debugPanelAdapter, "debugPanelAdapter");
        this.f158504a = debugPanelAdapter;
        ImageButton imageButton = (ImageButton) activity.findViewById(C21220R.id.toolbar_navigation_button);
        this.f158505b = (TextView) activity.findViewById(C21220R.id.toolbar_title);
        this.f158506c = (ProgressBar) activity.findViewById(C21220R.id.loading_view);
        RecyclerView recyclerView = (RecyclerView) activity.findViewById(C21220R.id.recycler_view);
        C22859yu c22859yu = new C22859yu();
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.at2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C22466sv.m140879a(onAction, view);
            }
        });
        recyclerView.setAdapter(debugPanelAdapter);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.addItemDecoration(c22859yu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m140879a(Function1 onAction, View view) {
        Intrinsics.m151744j(onAction, "$onAction");
        onAction.invoke(InterfaceC22211ov.d.f156478a);
    }

    /* JADX INFO: renamed from: a */
    public final void m140881a(@NotNull C22408rv state) {
        Intrinsics.m151744j(state, "state");
        if (state.m140509d()) {
            this.f158504a.submitList(CollectionsKt.m151042n());
            this.f158506c.setVisibility(0);
        } else {
            this.f158504a.submitList(state.m140508c());
            this.f158506c.setVisibility(8);
        }
        this.f158505b.setText(state.m140506a().m140497a());
    }
}
