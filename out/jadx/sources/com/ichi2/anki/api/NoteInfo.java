package com.ichi2.anki.api;

import android.database.Cursor;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0011\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0017B-\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/ichi2/anki/api/NoteInfo;", "", "", "id", "", "", "fields", "", "tags", "<init>", "(J[Ljava/lang/String;Ljava/util/Set;)V", "parent", "(Lcom/ichi2/anki/api/NoteInfo;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()[Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/Set;", "c", "()Ljava/lang/String;", "a", "J", "[Ljava/lang/String;", "Ljava/util/Set;", "Companion", "anki_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class NoteInfo {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String[] fields;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Set tags;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/ichi2/anki/api/NoteInfo$Companion;", "", "<init>", "()V", "Landroid/database/Cursor;", "cursor", "Lcom/ichi2/anki/api/NoteInfo;", "a", "(Landroid/database/Cursor;)Lcom/ichi2/anki/api/NoteInfo;", "anki_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final NoteInfo m90630a(Cursor cursor) {
            Intrinsics.m151744j(cursor, "cursor");
            try {
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow(BaseEntity.f107935ID);
                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("flds");
                int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("tags");
                String string = cursor.getString(columnIndexOrThrow2);
                Intrinsics.m151743i(string, "getString(...)");
                String[] strArrM90635e = Utils.m90635e(string);
                long j3 = cursor.getLong(columnIndexOrThrow);
                String string2 = cursor.getString(columnIndexOrThrow3);
                Intrinsics.m151743i(string2, "getString(...)");
                String[] strArrM90636f = Utils.m90636f(string2);
                return new NoteInfo(j3, strArrM90635e, new HashSet(Arrays.asList(Arrays.copyOf(strArrM90636f, strArrM90636f.length))), null);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    private NoteInfo(long j3, String[] strArr, Set set) {
        this.id = j3;
        this.fields = strArr;
        this.tags = set;
    }

    public /* synthetic */ NoteInfo(long j3, String[] strArr, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, strArr, set);
    }

    public NoteInfo(NoteInfo parent) {
        Intrinsics.m151744j(parent, "parent");
        this.id = parent.id;
        this.fields = (String[]) parent.fields.clone();
        this.tags = new HashSet(parent.tags);
    }

    /* JADX INFO: renamed from: a */
    public static final NoteInfo m90626a(Cursor cursor) {
        return INSTANCE.m90630a(cursor);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String[] getFields() {
        return this.fields;
    }

    /* JADX INFO: renamed from: c */
    public final String m90628c() {
        return getFields()[0];
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Set getTags() {
        return this.tags;
    }
}
