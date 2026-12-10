package com.p346my.target;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import com.p346my.target.common.menu.Menu;
import com.p346my.target.common.menu.MenuAction;
import com.p346my.target.common.menu.MenuFactory;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.f */
/* JADX INFO: loaded from: classes.dex */
public final class C17785f implements Menu.Listener {

    /* JADX INFO: renamed from: a */
    public final List f128085a;

    /* JADX INFO: renamed from: b */
    public final MenuFactory f128086b;

    /* JADX INFO: renamed from: c */
    public Map f128087c;

    /* JADX INFO: renamed from: d */
    public Menu f128088d;

    /* JADX INFO: renamed from: e */
    public C17751d.a f128089e;

    /* JADX INFO: renamed from: f */
    public WeakReference f128090f;

    public C17785f(List list, MenuFactory menuFactory) {
        this.f128085a = list;
        this.f128086b = menuFactory;
    }

    /* JADX INFO: renamed from: a */
    public static C17785f m116745a(List list, MenuFactory menuFactory) {
        return new C17785f(list, menuFactory);
    }

    /* JADX INFO: renamed from: a */
    public final void m116746a() {
        Menu menu = this.f128088d;
        if (menu == null) {
            return;
        }
        menu.dismiss();
        this.f128088d = null;
        this.f128087c = null;
    }

    /* JADX INFO: renamed from: a */
    public void m116747a(Context context) {
        if (this.f128085a.size() == 0) {
            return;
        }
        Menu menuCreateMenu = this.f128086b.createMenu();
        this.f128088d = menuCreateMenu;
        this.f128090f = new WeakReference(context);
        if (this.f128087c == null) {
            this.f128087c = new HashMap();
        }
        for (C17732c.a aVar : this.f128085a) {
            MenuAction menuAction = new MenuAction(aVar.f127916a, 0);
            menuCreateMenu.addAction(menuAction);
            this.f128087c.put(menuAction, aVar);
        }
        menuCreateMenu.addAction(new MenuAction("", 1));
        menuCreateMenu.setListener(this);
        menuCreateMenu.present(context);
    }

    /* JADX INFO: renamed from: a */
    public void m116748a(C17751d.a aVar) {
        this.f128089e = aVar;
    }

    /* JADX INFO: renamed from: b */
    public boolean m116749b() {
        return this.f128088d != null;
    }

    @Override // com.my.target.common.menu.Menu.Listener
    public void onActionClick(MenuAction menuAction) {
        C17751d.a aVar;
        String str;
        if (menuAction.style == 1) {
            m116746a();
            return;
        }
        WeakReference weakReference = this.f128090f;
        if (weakReference == null) {
            AbstractC17864ja.m117087a("AdChoicesOptionsController: there is no context, can't process action click");
            return;
        }
        Context context = (Context) weakReference.get();
        if (context == null) {
            AbstractC17864ja.m117087a("AdChoicesOptionsController: there is no context, can't process action click");
            return;
        }
        Map map = this.f128087c;
        if (map == null) {
            str = "AdChoicesOptionsController: there are no associatedOptions, can't process action click";
        } else {
            C17732c.a aVar2 = (C17732c.a) map.get(menuAction);
            if (aVar2 != null) {
                String str2 = aVar2.f127918c;
                if (!TextUtils.isEmpty(str2)) {
                    C17779ea.m116731c(str2, context);
                }
                if (aVar2.f127917b.equals("copy")) {
                    String str3 = aVar2.f127920e;
                    if (str3 != null) {
                        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copied id", str3));
                    }
                    m116746a();
                    return;
                }
                String str4 = aVar2.f127919d;
                if (!TextUtils.isEmpty(str4)) {
                    AbstractC17891l3.m117209a(str4, context);
                }
                if (aVar2.f127921f && (aVar = this.f128089e) != null) {
                    aVar.mo116641a(context);
                }
                m116746a();
                return;
            }
            str = "AdChoicesOptionsController: can't obtain option by menu action.";
        }
        AbstractC17864ja.m117087a(str);
    }
}
