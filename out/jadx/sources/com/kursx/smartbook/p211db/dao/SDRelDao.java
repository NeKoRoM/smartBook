package com.kursx.smartbook.p211db.dao;

import android.content.ContentResolver;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/SDRelDao;", "Lcom/kursx/smartbook/db/dao/RelDao;", "Landroid/content/ContentResolver;", "contentResolver", "<init>", "(Landroid/content/ContentResolver;)V", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "", "a", "(Lcom/kursx/smartbook/db/dao/WordsDao;)V", "Landroid/content/ContentResolver;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SDRelDao implements RelDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ContentResolver contentResolver;

    public SDRelDao(ContentResolver contentResolver) {
        Intrinsics.m151744j(contentResolver, "contentResolver");
        this.contentResolver = contentResolver;
    }

    @Override // com.kursx.smartbook.p211db.dao.RelDao
    /* JADX INFO: renamed from: a */
    public void mo101465a(WordsDao wordsDao) {
        Intrinsics.m151744j(wordsDao, "wordsDao");
        this.contentResolver.query(Uri.parse("content://kurs.englishteacher/relations/clear"), null, null, null, null);
    }
}
