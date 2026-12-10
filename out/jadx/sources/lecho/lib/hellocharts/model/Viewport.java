package lecho.lib.hellocharts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes5.dex */
public class Viewport implements Parcelable {
    public static final Parcelable.Creator<Viewport> CREATOR = new Parcelable.Creator<Viewport>() { // from class: lecho.lib.hellocharts.model.Viewport.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Viewport createFromParcel(Parcel parcel) {
            Viewport viewport = new Viewport();
            viewport.m161035e(parcel);
            return viewport;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Viewport[] newArray(int i3) {
            return new Viewport[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public float f183303b;

    /* JADX INFO: renamed from: c */
    public float f183304c;

    /* JADX INFO: renamed from: d */
    public float f183305d;

    /* JADX INFO: renamed from: f */
    public float f183306f;

    public Viewport() {
    }

    public Viewport(Viewport viewport) {
        if (viewport == null) {
            this.f183306f = 0.0f;
            this.f183305d = 0.0f;
            this.f183304c = 0.0f;
            this.f183303b = 0.0f;
            return;
        }
        this.f183303b = viewport.f183303b;
        this.f183304c = viewport.f183304c;
        this.f183305d = viewport.f183305d;
        this.f183306f = viewport.f183306f;
    }

    /* JADX INFO: renamed from: c */
    public final float m161033c() {
        return this.f183304c - this.f183306f;
    }

    /* JADX INFO: renamed from: d */
    public void m161034d(float f3, float f4) {
        this.f183303b += f3;
        this.f183304c -= f4;
        this.f183305d -= f3;
        this.f183306f += f4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public void m161035e(Parcel parcel) {
        this.f183303b = parcel.readFloat();
        this.f183304c = parcel.readFloat();
        this.f183305d = parcel.readFloat();
        this.f183306f = parcel.readFloat();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Viewport viewport = (Viewport) obj;
        return Float.floatToIntBits(this.f183306f) == Float.floatToIntBits(viewport.f183306f) && Float.floatToIntBits(this.f183303b) == Float.floatToIntBits(viewport.f183303b) && Float.floatToIntBits(this.f183305d) == Float.floatToIntBits(viewport.f183305d) && Float.floatToIntBits(this.f183304c) == Float.floatToIntBits(viewport.f183304c);
    }

    /* JADX INFO: renamed from: f */
    public void m161036f(float f3, float f4, float f5, float f6) {
        this.f183303b = f3;
        this.f183304c = f4;
        this.f183305d = f5;
        this.f183306f = f6;
    }

    /* JADX INFO: renamed from: g */
    public void m161037g(Viewport viewport) {
        this.f183303b = viewport.f183303b;
        this.f183304c = viewport.f183304c;
        this.f183305d = viewport.f183305d;
        this.f183306f = viewport.f183306f;
    }

    /* JADX INFO: renamed from: h */
    public void m161038h(float f3, float f4, float f5, float f6) {
        if (f3 >= f5 || f6 >= f4) {
            return;
        }
        float f7 = this.f183303b;
        float f8 = this.f183305d;
        if (f7 < f8) {
            float f9 = this.f183306f;
            float f10 = this.f183304c;
            if (f9 < f10) {
                if (f7 > f3) {
                    this.f183303b = f3;
                }
                if (f10 < f4) {
                    this.f183304c = f4;
                }
                if (f8 < f5) {
                    this.f183305d = f5;
                }
                if (f9 > f6) {
                    this.f183306f = f6;
                    return;
                }
                return;
            }
        }
        this.f183303b = f3;
        this.f183304c = f4;
        this.f183305d = f5;
        this.f183306f = f6;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f183306f) + 31) * 31) + Float.floatToIntBits(this.f183303b)) * 31) + Float.floatToIntBits(this.f183305d)) * 31) + Float.floatToIntBits(this.f183304c);
    }

    /* JADX INFO: renamed from: i */
    public void m161039i(Viewport viewport) {
        m161038h(viewport.f183303b, viewport.f183304c, viewport.f183305d, viewport.f183306f);
    }

    /* JADX INFO: renamed from: j */
    public final float m161040j() {
        return this.f183305d - this.f183303b;
    }

    public String toString() {
        return "Viewport [left=" + this.f183303b + ", top=" + this.f183304c + ", right=" + this.f183305d + ", bottom=" + this.f183306f + C14170v8.i.f104248e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeFloat(this.f183303b);
        parcel.writeFloat(this.f183304c);
        parcel.writeFloat(this.f183305d);
        parcel.writeFloat(this.f183306f);
    }
}
