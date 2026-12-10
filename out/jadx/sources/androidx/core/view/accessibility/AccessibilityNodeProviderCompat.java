package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class AccessibilityNodeProviderCompat {

    /* JADX INFO: renamed from: a */
    private final Object f36159a;

    /* JADX INFO: loaded from: classes.dex */
    static class AccessibilityNodeProviderApi19 extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a */
        final AccessibilityNodeProviderCompat f36160a;

        AccessibilityNodeProviderApi19(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
            this.f36160a = accessibilityNodeProviderCompat;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatMo21018b = this.f36160a.mo21018b(i3);
            if (accessibilityNodeInfoCompatMo21018b == null) {
                return null;
            }
            return accessibilityNodeInfoCompatMo21018b.m28369f1();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i3) {
            List listM28436c = this.f36160a.m28436c(str, i3);
            if (listM28436c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listM28436c.size();
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.add(((AccessibilityNodeInfoCompat) listM28436c.get(i4)).m28369f1());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i3) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatMo21019d = this.f36160a.mo21019d(i3);
            if (accessibilityNodeInfoCompatMo21019d == null) {
                return null;
            }
            return accessibilityNodeInfoCompatMo21019d.m28369f1();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i3, int i4, Bundle bundle) {
            return this.f36160a.mo21020f(i3, i4, bundle);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class AccessibilityNodeProviderApi26 extends AccessibilityNodeProviderApi19 {
        AccessibilityNodeProviderApi26(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
            super(accessibilityNodeProviderCompat);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i3, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f36160a.mo21017a(i3, AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo), str, bundle);
        }
    }

    public AccessibilityNodeProviderCompat() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f36159a = new AccessibilityNodeProviderApi26(this);
        } else {
            this.f36159a = new AccessibilityNodeProviderApi19(this);
        }
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.f36159a = obj;
    }

    /* JADX INFO: renamed from: a */
    public void mo21017a(int i3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: b */
    public AccessibilityNodeInfoCompat mo21018b(int i3) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public List m28436c(String str, int i3) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public AccessibilityNodeInfoCompat mo21019d(int i3) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m28437e() {
        return this.f36159a;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo21020f(int i3, int i4, Bundle bundle) {
        return false;
    }
}
