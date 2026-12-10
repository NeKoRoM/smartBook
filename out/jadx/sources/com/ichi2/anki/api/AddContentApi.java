package com.ichi2.anki.api;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ichi2.anki.FlashCardsContract;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.Command;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({Command.HTTP_HEADER_RANGE})
public final class AddContentApi {

    /* JADX INFO: renamed from: c */
    private static final String[] f95303c = {BaseEntity.f107935ID, "flds", "tags"};

    /* JADX INFO: renamed from: a */
    private final ContentResolver f95304a;

    /* JADX INFO: renamed from: b */
    private final Context f95305b;

    /* JADX INFO: loaded from: classes12.dex */
    private interface Compat {
        /* JADX INFO: renamed from: a */
        SparseArray mo90624a(long j3, List list);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class CompatV1 implements Compat {
        private CompatV1() {
        }

        @Override // com.ichi2.anki.api.AddContentApi.Compat
        /* JADX INFO: renamed from: a */
        public SparseArray mo90624a(long j3, List list) {
            String strM90623o = AddContentApi.this.m90623o(j3);
            String[] strArrM90620l = AddContentApi.this.m90620l(j3);
            if (strM90623o == null || strArrM90620l == null) {
                return null;
            }
            SparseArray sparseArray = new SparseArray();
            String str = String.format("%s:\"%%s\" note:\"%s\"", strArrM90620l[0], strM90623o);
            for (int i3 = 0; i3 < list.size(); i3++) {
                Cursor cursorQuery = AddContentApi.this.f95304a.query(FlashCardsContract.Note.f95298a, AddContentApi.f95303c, String.format(str, list.get(i3)), null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            m90625b(NoteInfo.m90626a(cursorQuery), sparseArray, i3);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    cursorQuery.close();
                }
            }
            return sparseArray;
        }

        /* JADX INFO: renamed from: b */
        protected void m90625b(NoteInfo noteInfo, SparseArray sparseArray, int i3) {
            int iIndexOfKey = sparseArray.indexOfKey(i3);
            if (iIndexOfKey >= 0) {
                ((List) sparseArray.valueAt(iIndexOfKey)).add(noteInfo);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(noteInfo);
            sparseArray.put(i3, arrayList);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class CompatV2 extends CompatV1 {
        private CompatV2() {
            super();
        }

        @Override // com.ichi2.anki.api.AddContentApi.CompatV1, com.ichi2.anki.api.AddContentApi.Compat
        /* JADX INFO: renamed from: a */
        public SparseArray mo90624a(long j3, List list) {
            HashSet hashSet = new HashSet(list.size());
            HashMap map = new HashMap(list.size());
            for (int i3 = 0; i3 < list.size(); i3++) {
                String str = (String) list.get(i3);
                hashSet.add(Long.valueOf(Utils.m90632b(str)));
                if (!map.containsKey(str)) {
                    map.put(str, new ArrayList());
                }
                ((List) map.get(str)).add(Integer.valueOf(i3));
            }
            Cursor cursorQuery = AddContentApi.this.f95304a.query(FlashCardsContract.Note.f95299b, AddContentApi.f95303c, String.format(Locale.US, "%s=%d and %s in (%s)", "mid", Long.valueOf(j3), "csum", TextUtils.join(StringUtils.COMMA, hashSet)), null, null);
            if (cursorQuery == null) {
                return null;
            }
            SparseArray sparseArray = new SparseArray();
            while (cursorQuery.moveToNext()) {
                try {
                    NoteInfo noteInfoM90626a = NoteInfo.m90626a(cursorQuery);
                    if (noteInfoM90626a != null && map.containsKey(noteInfoM90626a.m90628c())) {
                        List list2 = (List) map.get(noteInfoM90626a.m90628c());
                        int i4 = 0;
                        while (i4 < list2.size()) {
                            m90625b(i4 > 0 ? new NoteInfo(noteInfoM90626a) : noteInfoM90626a, sparseArray, ((Integer) list2.get(i4)).intValue());
                            i4++;
                        }
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            cursorQuery.close();
            return sparseArray;
        }
    }

    public AddContentApi(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f95305b = applicationContext;
        this.f95304a = applicationContext.getContentResolver();
    }

    /* JADX INFO: renamed from: f */
    private Uri m90611f(long j3, ContentValues contentValues) {
        Uri uriInsert = this.f95304a.insert(FlashCardsContract.Note.f95298a, contentValues);
        if (uriInsert == null) {
            return null;
        }
        Cursor cursorQuery = this.f95304a.query(Uri.withAppendedPath(uriInsert, "cards"), null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        while (cursorQuery.moveToNext()) {
            try {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("ord"));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("deck_id", Long.valueOf(j3));
                this.f95304a.update(Uri.withAppendedPath(Uri.withAppendedPath(uriInsert, "cards"), string), contentValues2, null, null);
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return uriInsert;
    }

    /* JADX INFO: renamed from: g */
    private Uri m90612g(long j3, long j4, String[] strArr, Set set) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mid", Long.valueOf(j3));
        contentValues.put("flds", Utils.m90633c(strArr));
        if (set != null) {
            contentValues.put("tags", Utils.m90634d(set));
        }
        return m90611f(j4, contentValues);
    }

    /* JADX INFO: renamed from: j */
    private Compat m90613j() {
        return m90618i() < 2 ? new CompatV1() : new CompatV2();
    }

    /* JADX INFO: renamed from: c */
    public Long m90614c(String str, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String str2, Long l2, Integer num) {
        if (strArr3.length != strArr2.length || strArr4.length != strArr2.length) {
            throw new IllegalArgumentException("cards, qfmt, and afmt arrays must all be same length");
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", str);
        contentValues.put("field_names", Utils.m90633c(strArr));
        contentValues.put("num_cards", Integer.valueOf(strArr2.length));
        contentValues.put("css", str2);
        contentValues.put("deck_id", l2);
        contentValues.put("sort_field_index", num);
        Uri uriInsert = this.f95304a.insert(FlashCardsContract.Model.f95296a, contentValues);
        if (uriInsert == null) {
            return null;
        }
        Uri uriWithAppendedPath = Uri.withAppendedPath(uriInsert, "templates");
        for (int i3 = 0; i3 < strArr2.length; i3++) {
            Uri uriWithAppendedPath2 = Uri.withAppendedPath(uriWithAppendedPath, Integer.toString(i3));
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("card_template_name", strArr2[i3]);
            contentValues2.put("question_format", strArr3[i3]);
            contentValues2.put("answer_format", strArr4[i3]);
            contentValues2.put("answer_format", strArr4[i3]);
            this.f95304a.update(uriWithAppendedPath2, contentValues2, null, null);
        }
        return Long.valueOf(Long.parseLong(uriInsert.getLastPathSegment()));
    }

    /* JADX INFO: renamed from: d */
    public Long m90615d(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("deck_name", str);
        Uri uriInsert = this.f95304a.insert(FlashCardsContract.Deck.f95293a, contentValues);
        if (uriInsert != null) {
            return Long.valueOf(Long.parseLong(uriInsert.getLastPathSegment()));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Long m90616e(long j3, long j4, String[] strArr, Set set) {
        Uri uriM90612g = m90612g(j3, j4, strArr, set);
        if (uriM90612g == null) {
            return null;
        }
        return Long.valueOf(Long.parseLong(uriM90612g.getLastPathSegment()));
    }

    /* JADX INFO: renamed from: h */
    public List m90617h(long j3, String str) {
        SparseArray sparseArrayMo90624a = m90613j().mo90624a(j3, Collections.singletonList(str));
        return sparseArrayMo90624a.size() == 0 ? Collections.emptyList() : (List) sparseArrayMo90624a.valueAt(0);
    }

    /* JADX INFO: renamed from: i */
    public int m90618i() {
        ProviderInfo providerInfoResolveContentProvider = this.f95305b.getPackageManager().resolveContentProvider("com.ichi2.anki.flashcards", 128);
        if (providerInfoResolveContentProvider == null) {
            return -1;
        }
        Bundle bundle = providerInfoResolveContentProvider.metaData;
        if (bundle == null || !bundle.containsKey("com.ichi2.anki.provider.spec")) {
            return 1;
        }
        return providerInfoResolveContentProvider.metaData.getInt("com.ichi2.anki.provider.spec");
    }

    /* JADX INFO: renamed from: k */
    public Map m90619k() {
        Cursor cursorQuery = this.f95304a.query(FlashCardsContract.Deck.f95293a, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        HashMap map = new HashMap();
        while (cursorQuery.moveToNext()) {
            try {
                long j3 = cursorQuery.getLong(cursorQuery.getColumnIndex("deck_id"));
                map.put(Long.valueOf(j3), cursorQuery.getString(cursorQuery.getColumnIndex("deck_name")));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return map;
    }

    /* JADX INFO: renamed from: l */
    public String[] m90620l(long j3) {
        Cursor cursorQuery = this.f95304a.query(Uri.withAppendedPath(FlashCardsContract.Model.f95296a, Long.toString(j3)), null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            return cursorQuery.moveToNext() ? Utils.m90635e(cursorQuery.getString(cursorQuery.getColumnIndex("field_names"))) : null;
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: renamed from: m */
    public Map m90621m() {
        return m90622n(1);
    }

    /* JADX INFO: renamed from: n */
    public Map m90622n(int i3) {
        Cursor cursorQuery = this.f95304a.query(FlashCardsContract.Model.f95296a, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        HashMap map = new HashMap();
        while (cursorQuery.moveToNext()) {
            try {
                long j3 = cursorQuery.getLong(cursorQuery.getColumnIndex(BaseEntity.f107935ID));
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("name"));
                if (Utils.m90635e(cursorQuery.getString(cursorQuery.getColumnIndex("field_names"))).length >= i3) {
                    map.put(Long.valueOf(j3), string);
                }
            } finally {
                cursorQuery.close();
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: o */
    public String m90623o(long j3) {
        return (String) m90621m().get(Long.valueOf(j3));
    }
}
