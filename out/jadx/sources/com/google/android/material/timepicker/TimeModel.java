package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new Parcelable.Creator<TimeModel>() { // from class: com.google.android.material.timepicker.TimeModel.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i3) {
            return new TimeModel[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final MaxInputValidator f85081b;

    /* JADX INFO: renamed from: c */
    private final MaxInputValidator f85082c;

    /* JADX INFO: renamed from: d */
    final int f85083d;

    /* JADX INFO: renamed from: f */
    int f85084f;

    /* JADX INFO: renamed from: g */
    int f85085g;

    /* JADX INFO: renamed from: h */
    int f85086h;

    /* JADX INFO: renamed from: i */
    int f85087i;

    public TimeModel() {
        this(0);
    }

    public TimeModel(int i3) {
        this(0, 0, 10, i3);
    }

    public TimeModel(int i3, int i4, int i5, int i6) {
        this.f85084f = i3;
        this.f85085g = i4;
        this.f85086h = i5;
        this.f85083d = i6;
        this.f85087i = m78603g(i3);
        this.f85081b = new MaxInputValidator(59);
        this.f85082c = new MaxInputValidator(i6 == 1 ? 23 : 12);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    /* JADX INFO: renamed from: a */
    public static String m78601a(Resources resources, CharSequence charSequence) {
        return m78602b(resources, charSequence, "%02d");
    }

    /* JADX INFO: renamed from: b */
    public static String m78602b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m78603g(int i3) {
        return i3 >= 12 ? 1 : 0;
    }

    /* JADX INFO: renamed from: c */
    public int m78604c() {
        return this.f85083d == 1 ? R.string.f81545j : R.string.f81547l;
    }

    /* JADX INFO: renamed from: d */
    public int m78605d() {
        if (this.f85083d == 1) {
            return this.f85084f % 24;
        }
        int i3 = this.f85084f;
        if (i3 % 12 == 0) {
            return 12;
        }
        return this.f85087i == 1 ? i3 - 12 : i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public MaxInputValidator m78606e() {
        return this.f85082c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f85084f == timeModel.f85084f && this.f85085g == timeModel.f85085g && this.f85083d == timeModel.f85083d && this.f85086h == timeModel.f85086h;
    }

    /* JADX INFO: renamed from: f */
    public MaxInputValidator m78607f() {
        return this.f85081b;
    }

    /* JADX INFO: renamed from: h */
    public void m78608h(int i3) {
        if (this.f85083d == 1) {
            this.f85084f = i3;
        } else {
            this.f85084f = (i3 % 12) + (this.f85087i != 1 ? 0 : 12);
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f85083d), Integer.valueOf(this.f85084f), Integer.valueOf(this.f85085g), Integer.valueOf(this.f85086h)});
    }

    /* JADX INFO: renamed from: i */
    public void m78609i(int i3) {
        this.f85085g = i3 % 60;
    }

    /* JADX INFO: renamed from: j */
    public void m78610j(int i3) {
        if (i3 != this.f85087i) {
            this.f85087i = i3;
            int i4 = this.f85084f;
            if (i4 < 12 && i3 == 1) {
                this.f85084f = i4 + 12;
            } else {
                if (i4 < 12 || i3 != 0) {
                    return;
                }
                this.f85084f = i4 - 12;
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f85084f);
        parcel.writeInt(this.f85085g);
        parcel.writeInt(this.f85086h);
        parcel.writeInt(this.f85083d);
    }
}
