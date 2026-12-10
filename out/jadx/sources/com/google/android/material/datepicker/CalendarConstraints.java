package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.ObjectsCompat;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new Parcelable.Creator<CalendarConstraints>() { // from class: com.google.android.material.datepicker.CalendarConstraints.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i3) {
            return new CalendarConstraints[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final Month f83130b;

    /* JADX INFO: renamed from: c */
    private final Month f83131c;

    /* JADX INFO: renamed from: d */
    private final DateValidator f83132d;

    /* JADX INFO: renamed from: f */
    private Month f83133f;

    /* JADX INFO: renamed from: g */
    private final int f83134g;

    /* JADX INFO: renamed from: h */
    private final int f83135h;

    /* JADX INFO: renamed from: i */
    private final int f83136i;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: f */
        static final long f83137f = UtcDates.m76490a(Month.m76429b(1900, 0).f83270h);

        /* JADX INFO: renamed from: g */
        static final long f83138g = UtcDates.m76490a(Month.m76429b(2100, 11).f83270h);

        /* JADX INFO: renamed from: a */
        private long f83139a;

        /* JADX INFO: renamed from: b */
        private long f83140b;

        /* JADX INFO: renamed from: c */
        private Long f83141c;

        /* JADX INFO: renamed from: d */
        private int f83142d;

        /* JADX INFO: renamed from: e */
        private DateValidator f83143e;

        Builder(CalendarConstraints calendarConstraints) {
            this.f83139a = f83137f;
            this.f83140b = f83138g;
            this.f83143e = DateValidatorPointForward.m76359a(Long.MIN_VALUE);
            this.f83139a = calendarConstraints.f83130b.f83270h;
            this.f83140b = calendarConstraints.f83131c.f83270h;
            this.f83141c = Long.valueOf(calendarConstraints.f83133f.f83270h);
            this.f83142d = calendarConstraints.f83134g;
            this.f83143e = calendarConstraints.f83132d;
        }

        /* JADX INFO: renamed from: a */
        public CalendarConstraints m76309a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f83143e);
            Month monthM76430c = Month.m76430c(this.f83139a);
            Month monthM76430c2 = Month.m76430c(this.f83140b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l2 = this.f83141c;
            return new CalendarConstraints(monthM76430c, monthM76430c2, dateValidator, l2 == null ? null : Month.m76430c(l2.longValue()), this.f83142d);
        }

        /* JADX INFO: renamed from: b */
        public Builder m76310b(long j3) {
            this.f83141c = Long.valueOf(j3);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface DateValidator extends Parcelable {
        /* JADX INFO: renamed from: n */
        boolean mo76311n(long j3);
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i3) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f83130b = month;
        this.f83131c = month2;
        this.f83133f = month3;
        this.f83134g = i3;
        this.f83132d = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i3 < 0 || i3 > UtcDates.m76507r().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f83136i = month.m76439l(month2) + 1;
        this.f83135h = (month2.f83267d - month.f83267d) + 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f83130b.equals(calendarConstraints.f83130b) && this.f83131c.equals(calendarConstraints.f83131c) && ObjectsCompat.m27654a(this.f83133f, calendarConstraints.f83133f) && this.f83134g == calendarConstraints.f83134g && this.f83132d.equals(calendarConstraints.f83132d);
    }

    /* JADX INFO: renamed from: f */
    Month m76298f(Month month) {
        if (month.compareTo(this.f83130b) < 0) {
            return this.f83130b;
        }
        return month.compareTo(this.f83131c) > 0 ? this.f83131c : month;
    }

    /* JADX INFO: renamed from: g */
    public DateValidator m76299g() {
        return this.f83132d;
    }

    /* JADX INFO: renamed from: h */
    Month m76300h() {
        return this.f83131c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f83130b, this.f83131c, this.f83133f, Integer.valueOf(this.f83134g), this.f83132d});
    }

    /* JADX INFO: renamed from: i */
    int m76301i() {
        return this.f83134g;
    }

    /* JADX INFO: renamed from: j */
    int m76302j() {
        return this.f83136i;
    }

    /* JADX INFO: renamed from: k */
    Month m76303k() {
        return this.f83133f;
    }

    /* JADX INFO: renamed from: l */
    Month m76304l() {
        return this.f83130b;
    }

    /* JADX INFO: renamed from: o */
    int m76305o() {
        return this.f83135h;
    }

    /* JADX INFO: renamed from: q */
    boolean m76306q(long j3) {
        if (this.f83130b.m76434g(1) <= j3) {
            Month month = this.f83131c;
            if (j3 <= month.m76434g(month.f83269g)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f83130b, 0);
        parcel.writeParcelable(this.f83131c, 0);
        parcel.writeParcelable(this.f83133f, 0);
        parcel.writeParcelable(this.f83132d, 0);
        parcel.writeInt(this.f83134g);
    }
}
