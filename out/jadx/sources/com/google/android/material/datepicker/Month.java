package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes2.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new Parcelable.Creator<Month>() { // from class: com.google.android.material.datepicker.Month.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.m76429b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i3) {
            return new Month[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final Calendar f83265b;

    /* JADX INFO: renamed from: c */
    final int f83266c;

    /* JADX INFO: renamed from: d */
    final int f83267d;

    /* JADX INFO: renamed from: f */
    final int f83268f;

    /* JADX INFO: renamed from: g */
    final int f83269g;

    /* JADX INFO: renamed from: h */
    final long f83270h;

    /* JADX INFO: renamed from: i */
    private String f83271i;

    private Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM76495f = UtcDates.m76495f(calendar);
        this.f83265b = calendarM76495f;
        this.f83266c = calendarM76495f.get(2);
        this.f83267d = calendarM76495f.get(1);
        this.f83268f = calendarM76495f.getMaximum(7);
        this.f83269g = calendarM76495f.getActualMaximum(5);
        this.f83270h = calendarM76495f.getTimeInMillis();
    }

    /* JADX INFO: renamed from: b */
    static Month m76429b(int i3, int i4) {
        Calendar calendarM76507r = UtcDates.m76507r();
        calendarM76507r.set(1, i3);
        calendarM76507r.set(2, i4);
        return new Month(calendarM76507r);
    }

    /* JADX INFO: renamed from: c */
    static Month m76430c(long j3) {
        Calendar calendarM76507r = UtcDates.m76507r();
        calendarM76507r.setTimeInMillis(j3);
        return new Month(calendarM76507r);
    }

    /* JADX INFO: renamed from: d */
    static Month m76431d() {
        return new Month(UtcDates.m76505p());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f83265b.compareTo(month.f83265b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    int m76433e(int i3) {
        int i4 = this.f83265b.get(7);
        if (i3 <= 0) {
            i3 = this.f83265b.getFirstDayOfWeek();
        }
        int i5 = i4 - i3;
        return i5 < 0 ? i5 + this.f83268f : i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f83266c == month.f83266c && this.f83267d == month.f83267d;
    }

    /* JADX INFO: renamed from: g */
    long m76434g(int i3) {
        Calendar calendarM76495f = UtcDates.m76495f(this.f83265b);
        calendarM76495f.set(5, i3);
        return calendarM76495f.getTimeInMillis();
    }

    /* JADX INFO: renamed from: h */
    int m76435h(long j3) {
        Calendar calendarM76495f = UtcDates.m76495f(this.f83265b);
        calendarM76495f.setTimeInMillis(j3);
        return calendarM76495f.get(5);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f83266c), Integer.valueOf(this.f83267d)});
    }

    /* JADX INFO: renamed from: i */
    String m76436i() {
        if (this.f83271i == null) {
            this.f83271i = DateStrings.m76351l(this.f83265b.getTimeInMillis());
        }
        return this.f83271i;
    }

    /* JADX INFO: renamed from: j */
    long m76437j() {
        return this.f83265b.getTimeInMillis();
    }

    /* JADX INFO: renamed from: k */
    Month m76438k(int i3) {
        Calendar calendarM76495f = UtcDates.m76495f(this.f83265b);
        calendarM76495f.add(2, i3);
        return new Month(calendarM76495f);
    }

    /* JADX INFO: renamed from: l */
    int m76439l(Month month) {
        if (this.f83265b instanceof GregorianCalendar) {
            return ((month.f83267d - this.f83267d) * 12) + (month.f83266c - this.f83266c);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f83267d);
        parcel.writeInt(this.f83266c);
    }
}
