package com.kursx.smartbook.p211db.migration;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.p211db.dao.BooksDaoImpl;
import com.kursx.smartbook.p211db.migration.Migration97;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.ASCIISecrets;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/db/migration/Migration97;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/dao/BooksDaoImpl;", "booksDao", "Landroid/database/sqlite/SQLiteDatabase;", "database", "", "c", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/dao/BooksDaoImpl;Landroid/database/sqlite/SQLiteDatabase;)V", "", "Lcom/kursx/smartbook/db/table/BookEntity;", "sbBooks", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Migration97 {

    /* JADX INFO: renamed from: a */
    public static final Migration97 f107927a = new Migration97();

    private Migration97() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final List m101539d(BooksDaoImpl booksDaoImpl) {
        return booksDaoImpl.m101456u("SELECT * FROM book WHERE filename LIKE '%.sb' OR filename LIKE '%.sb2'");
    }

    /* JADX INFO: renamed from: e */
    private static final List m101540e(Lazy lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m101541f(Preferences preferences, Lazy lazy, SBKey sbKey) {
        Intrinsics.m151744j(sbKey, "sbKey");
        Iterator it = m101540e(lazy).iterator();
        while (it.hasNext()) {
            preferences.m104932D(sbKey.m104992b(((BookEntity) it.next()).getFilename()), true);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m101542c(final Preferences prefs, final BooksDaoImpl booksDao, SQLiteDatabase database) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(database, "database");
        Object obj = null;
        Cursor cursorRawQuery = database.rawQuery("SELECT * FROM book", null);
        while (cursorRawQuery.moveToNext()) {
            int i3 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(BaseEntity.f107935ID));
            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("direction"));
            if (string == null) {
                database.execSQL("UPDATE book SET language = 'en' WHERE _id = " + i3);
            } else if (StringsKt.m158007W(string, "-", false, 2, obj)) {
                database.execSQL("UPDATE book SET language = '" + StringsKt.m157995O0(string, new String[]{"-"}, false, 0, 6, null).get(0) + "', translation = '" + StringsKt.m157995O0(string, new String[]{"-"}, false, 0, 6, null).get(1) + "' WHERE _id = " + i3);
            } else {
                database.execSQL("UPDATE book SET language = '" + string + "' WHERE _id = " + i3);
            }
            obj = null;
        }
        cursorRawQuery.close();
        database.execSQL("UPDATE book SET translation = 'ru' WHERE language IS NULL AND filename LIKE '%.sb' OR filename LIKE '%.sb2'");
        if (prefs.m104950k(SBKey.SD_SYNCHRONIZATION.f112666c, false)) {
            prefs.m104929A(SBKey.SYNCHRONIZATION.f112724c, SynchronizationApp.SmartDictionary.getId());
        }
        final Lazy lazyB = LazyKt.m150666b(new Function0() { // from class: j0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Migration97.m101539d(booksDao);
            }
        });
        Function1 function1 = new Function1() { // from class: j0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Migration97.m101541f(prefs, lazyB, (SBKey) obj2);
            }
        };
        SBKey.ONLINE_TRANSLATOR online_translator = SBKey.ONLINE_TRANSLATOR.f112637c;
        if (prefs.m104950k(online_translator, false)) {
            function1.invoke(online_translator);
        }
        SBKey.SETTINGS_AUTO_TRANSLATE settings_auto_translate = SBKey.SETTINGS_AUTO_TRANSLATE.f112674c;
        if (prefs.m104950k(settings_auto_translate, false)) {
            function1.invoke(settings_auto_translate);
        }
        if (prefs.m104950k(SBKey.EMPHASISES.f112594c, false)) {
            Iterator it = booksDao.m101456u("SELECT * FROM book WHERE language LIKE '%ru%'").iterator();
            while (it.hasNext()) {
                prefs.m104932D(SBKey.EMPHASISES.f112594c.m104992b(((BookEntity) it.next()).getFilename()), true);
            }
        }
        prefs.m104937I(SBKey.SETTINGS_AUTO_TRANSLATE.f112674c);
        prefs.m104937I(SBKey.SETTINGS_REVERSE_READING.f112698c);
        prefs.m104937I(SBKey.EMPHASISES.f112594c);
        prefs.m104937I(SBKey.ONLINE_TRANSLATOR.f112637c);
        ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
        if (Intrinsics.m151739e(prefs.m104958u(new SBKey(aSCIISecrets.m108153v(), null, 2, null)), "just-translated")) {
            prefs.m104931C(new SBKey(aSCIISecrets.m108153v(), null, 2, null), TextTranslator.Text.getId());
        }
    }
}
