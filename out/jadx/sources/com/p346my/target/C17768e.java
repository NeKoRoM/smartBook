package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.menu.Menu;
import com.p346my.target.common.menu.MenuAction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C17768e implements Menu {

    /* JADX INFO: renamed from: a */
    public final List f128013a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public WeakReference f128014b = null;

    /* JADX INFO: renamed from: c */
    public WeakReference f128015c;

    @Override // com.p346my.target.common.menu.Menu
    public void addAction(MenuAction menuAction) {
        this.f128013a.add(menuAction);
    }

    @Override // com.p346my.target.common.menu.Menu
    public void dismiss() {
        String str;
        WeakReference weakReference = this.f128015c;
        if (weakReference == null) {
            str = "AdChoicesOptionMenu: can't dismiss not existing view";
        } else {
            C17802g c17802g = (C17802g) weakReference.get();
            if (c17802g != null) {
                c17802g.m116809a();
                return;
            }
            str = "AdChoicesOptionMenu: can't dismiss not existing or garbage-collected view";
        }
        AbstractC17864ja.m117087a(str);
    }

    @Override // com.p346my.target.common.menu.Menu
    public void present(Context context) {
        if (this.f128013a.isEmpty()) {
            AbstractC17864ja.m117087a("AdChoicesOptionMenu: there are no actions, can't present.");
        } else {
            if (this.f128014b == null) {
                AbstractC17864ja.m117087a("AdChoicesOptionMenu: there is no listener, can't present");
                return;
            }
            C17802g c17802g = new C17802g(context, this.f128013a, this.f128014b);
            this.f128015c = new WeakReference(c17802g);
            c17802g.m116812b();
        }
    }

    @Override // com.p346my.target.common.menu.Menu
    public void setListener(Menu.Listener listener) {
        this.f128014b = new WeakReference(listener);
    }
}
