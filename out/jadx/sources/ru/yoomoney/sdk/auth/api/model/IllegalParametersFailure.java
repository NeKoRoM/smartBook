package ru.yoomoney.sdk.auth.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/IllegalParametersFailure;", "Lru/yoomoney/sdk/auth/api/model/Failure;", "parameterNames", "", "", "(Ljava/util/List;)V", "getParameterNames", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class IllegalParametersFailure extends Failure {

    @NotNull
    public static final Parcelable.Creator<IllegalParametersFailure> CREATOR = new Creator();

    @Nullable
    private final List<String> parameterNames;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<IllegalParametersFailure> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final IllegalParametersFailure createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new IllegalParametersFailure(parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final IllegalParametersFailure[] newArray(int i3) {
            return new IllegalParametersFailure[i3];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IllegalParametersFailure() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public IllegalParametersFailure(@Nullable List<String> list) {
        super(null);
        this.parameterNames = list;
    }

    public /* synthetic */ IllegalParametersFailure(List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IllegalParametersFailure copy$default(IllegalParametersFailure illegalParametersFailure, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = illegalParametersFailure.parameterNames;
        }
        return illegalParametersFailure.copy(list);
    }

    @Nullable
    public final List<String> component1() {
        return this.parameterNames;
    }

    @NotNull
    public final IllegalParametersFailure copy(@Nullable List<String> parameterNames) {
        return new IllegalParametersFailure(parameterNames);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IllegalParametersFailure) && Intrinsics.m151739e(this.parameterNames, ((IllegalParametersFailure) other).parameterNames);
    }

    @Nullable
    public final List<String> getParameterNames() {
        return this.parameterNames;
    }

    public int hashCode() {
        List<String> list = this.parameterNames;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "IllegalParametersFailure(parameterNames=" + this.parameterNames + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeStringList(this.parameterNames);
    }
}
