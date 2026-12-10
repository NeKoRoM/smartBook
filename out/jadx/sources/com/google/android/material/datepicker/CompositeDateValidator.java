package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {

    /* JADX INFO: renamed from: b */
    private final Operator f83160b;

    /* JADX INFO: renamed from: c */
    private final List f83161c;

    /* JADX INFO: renamed from: d */
    private static final Operator f83158d = new Operator() { // from class: com.google.android.material.datepicker.CompositeDateValidator.1
        @Override // com.google.android.material.datepicker.CompositeDateValidator.Operator
        /* JADX INFO: renamed from: a */
        public boolean mo76319a(List list, long j3) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) it.next();
                if (dateValidator != null && dateValidator.mo76311n(j3)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.Operator
        public int getId() {
            return 1;
        }
    };

    /* JADX INFO: renamed from: f */
    private static final Operator f83159f = new Operator() { // from class: com.google.android.material.datepicker.CompositeDateValidator.2
        @Override // com.google.android.material.datepicker.CompositeDateValidator.Operator
        /* JADX INFO: renamed from: a */
        public boolean mo76319a(List list, long j3) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) it.next();
                if (dateValidator != null && !dateValidator.mo76311n(j3)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.Operator
        public int getId() {
            return 2;
        }
    };
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new Parcelable.Creator<CompositeDateValidator>() { // from class: com.google.android.material.datepicker.CompositeDateValidator.3
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator createFromParcel(Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
            int i3 = parcel.readInt();
            Operator operator = (i3 != 2 && i3 == 1) ? CompositeDateValidator.f83158d : CompositeDateValidator.f83159f;
            return new CompositeDateValidator((List) Preconditions.m27670h(arrayList), operator);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator[] newArray(int i3) {
            return new CompositeDateValidator[i3];
        }
    };

    /* JADX INFO: loaded from: classes7.dex */
    private interface Operator {
        /* JADX INFO: renamed from: a */
        boolean mo76319a(List list, long j3);

        int getId();
    }

    private CompositeDateValidator(List list, Operator operator) {
        this.f83161c = list;
        this.f83160b = operator;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f83161c.equals(compositeDateValidator.f83161c) && this.f83160b.getId() == compositeDateValidator.f83160b.getId();
    }

    public int hashCode() {
        return this.f83161c.hashCode();
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    /* JADX INFO: renamed from: n */
    public boolean mo76311n(long j3) {
        return this.f83160b.mo76319a(this.f83161c, j3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeList(this.f83161c);
        parcel.writeInt(this.f83160b.getId());
    }
}
