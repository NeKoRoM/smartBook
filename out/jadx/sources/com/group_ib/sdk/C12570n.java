package com.group_ib.sdk;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.n */
/* JADX INFO: loaded from: classes9.dex */
public class C12570n {

    /* JADX INFO: renamed from: a */
    public int f94319a;

    /* JADX INFO: renamed from: b */
    public final String f94320b;

    /* JADX INFO: renamed from: c */
    public final LinkedList f94321c = new LinkedList();

    /* JADX INFO: renamed from: com.group_ib.sdk.n$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        JSONObject mo89077a(int i3);

        /* JADX INFO: renamed from: a */
        void mo89078a();

        /* JADX INFO: renamed from: b */
        int mo89079b();

        boolean equals(Object obj);
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.n$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static class b implements a {

        /* JADX INFO: renamed from: m */
        public static final /* synthetic */ boolean f94322m = true;

        /* JADX INFO: renamed from: a */
        public View f94323a;

        /* JADX INFO: renamed from: b */
        public final int f94324b;

        /* JADX INFO: renamed from: c */
        public int f94325c;

        /* JADX INFO: renamed from: d */
        public String f94326d;

        /* JADX INFO: renamed from: e */
        public boolean f94327e = false;

        /* JADX INFO: renamed from: f */
        public boolean f94328f = false;

        /* JADX INFO: renamed from: g */
        public boolean f94329g = false;

        /* JADX INFO: renamed from: h */
        public String f94330h = null;

        /* JADX INFO: renamed from: i */
        public final int f94331i;

        /* JADX INFO: renamed from: j */
        public final int f94332j;

        /* JADX INFO: renamed from: k */
        public int f94333k;

        /* JADX INFO: renamed from: l */
        public int f94334l;

        public b(View view, int[] iArr, int i3) {
            this.f94323a = view;
            this.f94324b = i3;
            this.f94331i = iArr[0];
            this.f94332j = iArr[1];
        }

        @Override // com.group_ib.sdk.C12570n.a
        /* JADX INFO: renamed from: a */
        public final JSONObject mo89077a(int i3) {
            JSONObject jSONObject = new JSONObject();
            try {
                String str = this.f94326d;
                if (str != null) {
                    jSONObject.put("class", str);
                }
                String str2 = this.f94330h;
                if (str2 != null) {
                    jSONObject.put("name", str2);
                } else {
                    int i4 = this.f94325c;
                    if (i4 != -1) {
                        jSONObject.put("id", i4);
                    }
                }
                int i5 = this.f94324b;
                if (i5 != 0) {
                    jSONObject.put("index", i5);
                }
                if ((i3 & 2) != 0) {
                    jSONObject.put("properties", new JSONObject().put("enabled", this.f94327e).put("clickable", this.f94328f).put("focusable", this.f94329g));
                }
                if ((i3 & 1) == 0) {
                    return jSONObject;
                }
                jSONObject.put("geometry", new JSONObject().put(TtmlNode.LEFT, this.f94331i).put("top", this.f94332j).put("w", this.f94333k).put("h", this.f94334l));
                return jSONObject;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // com.group_ib.sdk.C12570n.a
        /* JADX INFO: renamed from: a */
        public final void mo89078a() {
            View view = this.f94323a;
            if (view != null) {
                int id = view.getId();
                this.f94325c = id;
                if (id != -1) {
                    char[] cArr = C12548i0.f94288a;
                    if ((id >>> 24) != 0) {
                        try {
                            this.f94330h = this.f94323a.getResources().getResourceEntryName(this.f94325c);
                        } catch (Exception unused) {
                        }
                    }
                }
                String name = this.f94323a.getClass().getName();
                this.f94326d = name;
                if (name.lastIndexOf(".") > 0) {
                    String str = this.f94326d;
                    this.f94326d = str.substring(str.lastIndexOf(".") + 1);
                }
                this.f94333k = this.f94323a.getWidth();
                this.f94334l = this.f94323a.getHeight();
                this.f94327e = this.f94323a.isEnabled();
                this.f94328f = this.f94323a.isClickable();
                this.f94329g = this.f94323a.isFocusable();
                this.f94323a = null;
            }
        }

        @Override // com.group_ib.sdk.C12570n.a
        /* JADX INFO: renamed from: b */
        public final int mo89079b() {
            if (f94322m || this.f94323a == null) {
                return this.f94325c;
            }
            throw new AssertionError();
        }

        @Override // com.group_ib.sdk.C12570n.a
        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f94325c == this.f94325c && this.f94324b == bVar.f94324b && this.f94326d.equals(bVar.f94326d);
        }
    }

    public C12570n(Activity activity) {
        String localClassName = activity.getLocalClassName();
        this.f94320b = localClassName;
        this.f94319a = localClassName.hashCode();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m89073d(ViewGroup viewGroup, float f3, float f4, LinkedList linkedList, LinkedList linkedList2) {
        b bVar;
        boolean z2 = false;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int[] iArr = new int[2];
            childAt.getLocationOnScreen(iArr);
            if (childAt.isShown()) {
                int i3 = iArr[0];
                if (i3 <= f3 && f3 < childAt.getWidth() + i3) {
                    int i4 = iArr[1];
                    if (i4 <= f4 && f4 < childAt.getHeight() + i4) {
                        if (childAt instanceof ViewGroup) {
                            if (m89073d((ViewGroup) childAt, f3, f4, linkedList, linkedList2) || childAt.isClickable()) {
                                bVar = new b(childAt, iArr, childCount);
                                linkedList.addFirst(bVar);
                                z2 = true;
                            }
                        } else if (childAt.isClickable()) {
                            bVar = new b(childAt, iArr, childCount);
                            linkedList.addFirst(bVar);
                            z2 = true;
                        }
                        if (linkedList2 != null) {
                            linkedList2.addFirst(new b(childAt, iArr, childCount));
                            linkedList2 = null;
                        }
                        if (z2) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final JSONArray m89074a() {
        if (this.f94321c.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            int i3 = 3;
            int i4 = 3;
            for (int size = this.f94321c.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f94321c.get(size);
                if (i3 <= 0 || !(aVar instanceof b)) {
                    jSONArray.put(size, aVar.mo89077a(0));
                } else {
                    jSONArray.put(size, aVar.mo89077a(i4));
                    i3--;
                    if ((i4 & 2) != 0) {
                        i4 = 1;
                    }
                }
            }
        } catch (Exception unused) {
            C12572n1.m89094h("ActivityElement", "Failed to get view hierarchy");
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public final void m89075b(Activity activity, MotionEvent motionEvent, HashMap map) {
        a aVar;
        Window window = activity.getWindow();
        if (window != null) {
            View decorView = window.getDecorView();
            if (decorView instanceof ViewGroup) {
                LinkedList<b> linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                m89073d((ViewGroup) decorView, motionEvent.getX(), motionEvent.getY(), linkedList, linkedList2);
                if (linkedList.size() == 0) {
                    linkedList = linkedList2;
                }
                for (b bVar : linkedList) {
                    if (map != null && (aVar = (a) map.get(bVar.f94323a)) != null) {
                        aVar.mo89078a();
                        this.f94321c.add(aVar);
                        this.f94319a = aVar.mo89079b() + this.f94319a;
                    }
                    bVar.mo89078a();
                    this.f94321c.add(bVar);
                    this.f94319a = bVar.mo89079b() + this.f94319a;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m89076c(C12602v.a aVar) {
        aVar.mo89078a();
        this.f94321c.addFirst(aVar);
        this.f94319a = aVar.mo89079b() + this.f94319a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12570n)) {
            return false;
        }
        C12570n c12570n = (C12570n) obj;
        if (c12570n.f94321c.size() != this.f94321c.size() || !c12570n.f94320b.equals(this.f94320b)) {
            return false;
        }
        Iterator itDescendingIterator = this.f94321c.descendingIterator();
        Iterator itDescendingIterator2 = c12570n.f94321c.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            if (!((a) itDescendingIterator.next()).equals(itDescendingIterator2.next())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f94319a;
    }
}
