package lecho.lib.hellocharts.model;

import com.json.C14170v8;

/* JADX INFO: loaded from: classes3.dex */
public class SelectedValue {

    /* JADX INFO: renamed from: a */
    private int f183279a;

    /* JADX INFO: renamed from: b */
    private int f183280b;

    /* JADX INFO: renamed from: c */
    private SelectedValueType f183281c = SelectedValueType.NONE;

    /* JADX INFO: loaded from: classes2.dex */
    public enum SelectedValueType {
        NONE,
        LINE,
        COLUMN
    }

    public SelectedValue() {
        m161010a();
    }

    /* JADX INFO: renamed from: a */
    public void m161010a() {
        m161015f(Integer.MIN_VALUE, Integer.MIN_VALUE, SelectedValueType.NONE);
    }

    /* JADX INFO: renamed from: b */
    public int m161011b() {
        return this.f183279a;
    }

    /* JADX INFO: renamed from: c */
    public int m161012c() {
        return this.f183280b;
    }

    /* JADX INFO: renamed from: d */
    public SelectedValueType m161013d() {
        return this.f183281c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m161014e() {
        return this.f183279a >= 0 && this.f183280b >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SelectedValue selectedValue = (SelectedValue) obj;
        return this.f183279a == selectedValue.f183279a && this.f183280b == selectedValue.f183280b && this.f183281c == selectedValue.f183281c;
    }

    /* JADX INFO: renamed from: f */
    public void m161015f(int i3, int i4, SelectedValueType selectedValueType) {
        this.f183279a = i3;
        this.f183280b = i4;
        if (selectedValueType != null) {
            this.f183281c = selectedValueType;
        } else {
            this.f183281c = SelectedValueType.NONE;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m161016g(SelectedValue selectedValue) {
        this.f183279a = selectedValue.f183279a;
        this.f183280b = selectedValue.f183280b;
        this.f183281c = selectedValue.f183281c;
    }

    public int hashCode() {
        int i3 = (((this.f183279a + 31) * 31) + this.f183280b) * 31;
        SelectedValueType selectedValueType = this.f183281c;
        return i3 + (selectedValueType == null ? 0 : selectedValueType.hashCode());
    }

    public String toString() {
        return "SelectedValue [firstIndex=" + this.f183279a + ", secondIndex=" + this.f183280b + ", type=" + this.f183281c + C14170v8.i.f104248e;
    }
}
