package com.yandex.div.internal.widget.menu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.PopupMenu;
import com.yandex.div.R;

/* JADX INFO: loaded from: classes13.dex */
public class OverflowMenuWrapper {

    /* JADX INFO: renamed from: a */
    private final Context f136026a;

    /* JADX INFO: renamed from: b */
    private final View f136027b;

    /* JADX INFO: renamed from: c */
    private final ViewGroup f136028c;

    /* JADX INFO: renamed from: d */
    private int f136029d;

    /* JADX INFO: renamed from: e */
    private int f136030e;

    /* JADX INFO: renamed from: f */
    private int f136031f;

    /* JADX INFO: renamed from: g */
    private int f136032g;

    /* JADX INFO: renamed from: h */
    private int f136033h;

    /* JADX INFO: renamed from: i */
    private Listener f136034i;

    /* JADX INFO: renamed from: j */
    private View[] f136035j;

    /* JADX INFO: renamed from: k */
    private View[] f136036k;

    /* JADX INFO: renamed from: l */
    private boolean f136037l;

    /* JADX INFO: renamed from: m */
    private final int f136038m;

    /* JADX INFO: renamed from: n */
    private final int f136039n;

    /* JADX INFO: renamed from: o */
    private PopupMenu f136040o;

    /* JADX INFO: loaded from: classes8.dex */
    public interface Listener {

        /* JADX INFO: loaded from: classes11.dex */
        public static class Simple implements Listener {
            @Override // com.yandex.div.internal.widget.menu.OverflowMenuWrapper.Listener
            /* JADX INFO: renamed from: a */
            public void mo121447a(PopupMenu popupMenu) {
            }

            @Override // com.yandex.div.internal.widget.menu.OverflowMenuWrapper.Listener
            /* JADX INFO: renamed from: b */
            public void mo123869b() {
            }
        }

        /* JADX INFO: renamed from: a */
        void mo121447a(PopupMenu popupMenu);

        /* JADX INFO: renamed from: b */
        void mo123869b();
    }

    public OverflowMenuWrapper(Context context, View view, ViewGroup viewGroup) {
        this(context, view, viewGroup, R.dimen.f131602d, R.dimen.f131603e);
    }

    public OverflowMenuWrapper(Context context, View view, ViewGroup viewGroup, int i3, int i4) {
        this.f136029d = 51;
        this.f136030e = -1;
        this.f136031f = 255;
        this.f136032g = 83;
        this.f136033h = R.drawable.f131610b;
        this.f136035j = null;
        this.f136036k = null;
        this.f136037l = false;
        this.f136026a = context;
        this.f136027b = view;
        this.f136028c = viewGroup;
        this.f136038m = i3;
        this.f136039n = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m123865c(View view) {
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view, this.f136032g);
        Listener listener = this.f136034i;
        if (listener != null) {
            listener.mo121447a(popupMenu);
        }
        popupMenu.m1673c();
        Listener listener2 = this.f136034i;
        if (listener2 != null) {
            listener2.mo123869b();
        }
        this.f136040o = popupMenu;
    }

    /* JADX INFO: renamed from: b */
    public View.OnClickListener m123866b() {
        return new View.OnClickListener() { // from class: com.yandex.div.internal.widget.menu.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f136041b.m123865c(view);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public OverflowMenuWrapper m123867d(Listener listener) {
        this.f136034i = listener;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public OverflowMenuWrapper m123868e(int i3) {
        this.f136029d = i3;
        return this;
    }
}
