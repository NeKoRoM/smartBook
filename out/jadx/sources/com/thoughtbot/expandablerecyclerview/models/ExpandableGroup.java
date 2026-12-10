package com.thoughtbot.expandablerecyclerview.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class ExpandableGroup<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ExpandableGroup> CREATOR = new Parcelable.Creator<ExpandableGroup>() { // from class: com.thoughtbot.expandablerecyclerview.models.ExpandableGroup.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExpandableGroup createFromParcel(Parcel parcel) {
            return new ExpandableGroup(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExpandableGroup[] newArray(int i3) {
            return new ExpandableGroup[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private String f131176b;

    /* JADX INFO: renamed from: c */
    private List f131177c;

    protected ExpandableGroup(Parcel parcel) {
        this.f131176b = parcel.readString();
        byte b3 = parcel.readByte();
        int i3 = parcel.readInt();
        if (b3 != 1) {
            this.f131177c = null;
            return;
        }
        this.f131177c = new ArrayList(i3);
        parcel.readList(this.f131177c, ((Class) parcel.readSerializable()).getClassLoader());
    }

    public ExpandableGroup(String str, List list) {
        this.f131176b = str;
        this.f131177c = list;
    }

    /* JADX INFO: renamed from: c */
    public int m119701c() {
        List list = this.f131177c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: d */
    public List m119702d() {
        return this.f131177c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getTitle() {
        return this.f131176b;
    }

    public String toString() {
        return "ExpandableGroup{title='" + this.f131176b + "', items=" + this.f131177c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f131176b);
        if (this.f131177c == null) {
            parcel.writeByte((byte) 0);
            parcel.writeInt(0);
            return;
        }
        parcel.writeByte((byte) 1);
        parcel.writeInt(this.f131177c.size());
        if (this.f131177c.size() > 0) {
            parcel.writeSerializable(((Parcelable) this.f131177c.get(0)).getClass());
        }
        parcel.writeList(this.f131177c);
    }
}
