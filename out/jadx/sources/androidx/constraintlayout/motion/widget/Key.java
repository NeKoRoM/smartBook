package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes12.dex */
public abstract class Key {

    /* JADX INFO: renamed from: f */
    public static int f33396f = -1;

    /* JADX INFO: renamed from: a */
    int f33397a;

    /* JADX INFO: renamed from: b */
    int f33398b;

    /* JADX INFO: renamed from: c */
    String f33399c;

    /* JADX INFO: renamed from: d */
    protected int f33400d;

    /* JADX INFO: renamed from: e */
    HashMap f33401e;

    public Key() {
        int i3 = f33396f;
        this.f33397a = i3;
        this.f33398b = i3;
        this.f33399c = null;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo25606a(HashMap map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract Key clone();

    /* JADX INFO: renamed from: c */
    public Key mo25608c(Key key) {
        this.f33397a = key.f33397a;
        this.f33398b = key.f33398b;
        this.f33399c = key.f33399c;
        this.f33400d = key.f33400d;
        this.f33401e = key.f33401e;
        return this;
    }

    /* JADX INFO: renamed from: d */
    abstract void mo25609d(HashSet hashSet);

    /* JADX INFO: renamed from: e */
    abstract void mo25610e(Context context, AttributeSet attributeSet);

    /* JADX INFO: renamed from: f */
    boolean m25611f(String str) {
        String str2 = this.f33399c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    /* JADX INFO: renamed from: g */
    public void m25612g(int i3) {
        this.f33397a = i3;
    }

    /* JADX INFO: renamed from: h */
    public void mo25613h(HashMap map) {
    }

    /* JADX INFO: renamed from: i */
    public Key m25614i(int i3) {
        this.f33398b = i3;
        return this;
    }

    /* JADX INFO: renamed from: j */
    boolean m25615j(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    /* JADX INFO: renamed from: k */
    float m25616k(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    /* JADX INFO: renamed from: l */
    int m25617l(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}
