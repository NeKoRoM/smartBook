package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.google.android.material.internal.MaterialCheckable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
@UiThread
public class CheckableGroup<T extends MaterialCheckable<T>> {

    /* JADX INFO: renamed from: a */
    private final Map f83555a;

    /* JADX INFO: renamed from: b */
    private final Set f83556b;

    /* JADX INFO: renamed from: c */
    private OnCheckedStateChangeListener f83557c;

    /* JADX INFO: renamed from: d */
    private boolean f83558d;

    /* JADX INFO: renamed from: e */
    private boolean f83559e;

    public interface OnCheckedStateChangeListener {
        /* JADX INFO: renamed from: a */
        void mo75806a(Set set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public boolean m76758g(MaterialCheckable materialCheckable) {
        int id = materialCheckable.getId();
        if (this.f83556b.contains(Integer.valueOf(id))) {
            return false;
        }
        MaterialCheckable materialCheckable2 = (MaterialCheckable) this.f83555a.get(Integer.valueOf(m76766k()));
        if (materialCheckable2 != null) {
            m76760q(materialCheckable2, false);
        }
        boolean zAdd = this.f83556b.add(Integer.valueOf(id));
        if (!materialCheckable.isChecked()) {
            materialCheckable.setChecked(true);
        }
        return zAdd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m76759m() {
        OnCheckedStateChangeListener onCheckedStateChangeListener = this.f83557c;
        if (onCheckedStateChangeListener != null) {
            onCheckedStateChangeListener.mo75806a(m76764i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public boolean m76760q(MaterialCheckable materialCheckable, boolean z2) {
        int id = materialCheckable.getId();
        if (!this.f83556b.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z2 && this.f83556b.size() == 1 && this.f83556b.contains(Integer.valueOf(id))) {
            materialCheckable.setChecked(true);
            return false;
        }
        boolean zRemove = this.f83556b.remove(Integer.valueOf(id));
        if (materialCheckable.isChecked()) {
            materialCheckable.setChecked(false);
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: e */
    public void m76761e(MaterialCheckable materialCheckable) {
        this.f83555a.put(Integer.valueOf(materialCheckable.getId()), materialCheckable);
        if (materialCheckable.isChecked()) {
            m76758g(materialCheckable);
        }
        materialCheckable.setInternalOnCheckedChangeListener(new MaterialCheckable.OnCheckedChangeListener<T>() { // from class: com.google.android.material.internal.CheckableGroup.1
            @Override // com.google.android.material.internal.MaterialCheckable.OnCheckedChangeListener
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo76771a(MaterialCheckable materialCheckable2, boolean z2) {
                if (!z2) {
                    CheckableGroup checkableGroup = CheckableGroup.this;
                    if (!checkableGroup.m76760q(materialCheckable2, checkableGroup.f83559e)) {
                        return;
                    }
                } else if (!CheckableGroup.this.m76758g(materialCheckable2)) {
                    return;
                }
                CheckableGroup.this.m76759m();
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public void m76762f(int i3) {
        MaterialCheckable materialCheckable = (MaterialCheckable) this.f83555a.get(Integer.valueOf(i3));
        if (materialCheckable != null && m76758g(materialCheckable)) {
            m76759m();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m76763h() {
        boolean zIsEmpty = this.f83556b.isEmpty();
        Iterator it = this.f83555a.values().iterator();
        while (it.hasNext()) {
            m76760q((MaterialCheckable) it.next(), false);
        }
        if (zIsEmpty) {
            return;
        }
        m76759m();
    }

    /* JADX INFO: renamed from: i */
    public Set m76764i() {
        return new HashSet(this.f83556b);
    }

    /* JADX INFO: renamed from: j */
    public List m76765j(ViewGroup viewGroup) {
        Set setM76764i = m76764i();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if ((childAt instanceof MaterialCheckable) && setM76764i.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public int m76766k() {
        if (!this.f83558d || this.f83556b.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f83556b.iterator().next()).intValue();
    }

    /* JADX INFO: renamed from: l */
    public boolean m76767l() {
        return this.f83558d;
    }

    /* JADX INFO: renamed from: n */
    public void m76768n(MaterialCheckable materialCheckable) {
        materialCheckable.setInternalOnCheckedChangeListener(null);
        this.f83555a.remove(Integer.valueOf(materialCheckable.getId()));
        this.f83556b.remove(Integer.valueOf(materialCheckable.getId()));
    }

    /* JADX INFO: renamed from: o */
    public void m76769o(boolean z2) {
        this.f83559e = z2;
    }

    /* JADX INFO: renamed from: p */
    public void m76770p(boolean z2) {
        if (this.f83558d != z2) {
            this.f83558d = z2;
            m76763h();
        }
    }
}
