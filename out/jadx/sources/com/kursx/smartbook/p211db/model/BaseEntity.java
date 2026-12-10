package com.kursx.smartbook.p211db.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/db/model/BaseEntity;", "", "<init>", "()V", "id", "", "getId", "()I", "setId", "(I)V", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class BaseEntity {

    /* JADX INFO: renamed from: ID */
    @NotNull
    public static final String f107935ID = "_id";

    @SerializedName(f107935ID)
    private int id;

    public final int getId() {
        return this.id;
    }

    public final void setId(int i3) {
        this.id = i3;
    }
}
