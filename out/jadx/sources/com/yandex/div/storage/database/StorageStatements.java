package com.yandex.div.storage.database;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteStatement;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.storage.RawDataAndMetadata;
import com.yandex.div.storage.rawjson.RawJson;
import com.yandex.div.storage.templates.Template;
import com.yandex.div.storage.util.SqlExtensionsKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0014\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d¢\u0006\u0004\b\u001f\u0010 J8\u0010'\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00062!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b'\u0010(J@\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b*\u0010+J0\u0010/\u001a\u00020\f2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b/\u00100J#\u00101\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010\u001c¨\u00064"}, m150671d2 = {"Lcom/yandex/div/storage/database/StorageStatements;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Collection;)Ljava/lang/String;", "", "Lcom/yandex/div/storage/templates/Template;", "templates", "Lcom/yandex/div/storage/database/StorageStatement;", "m", "(Ljava/util/List;)Lcom/yandex/div/storage/database/StorageStatement;", "Lcom/yandex/div/storage/rawjson/RawJson;", "rawJsons", "Lkotlin/Function1;", "", "onFailedTransactions", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/database/StorageStatement;", "groupId", "Lcom/yandex/div/storage/RawDataAndMetadata;", "cards", "i", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/database/StorageStatement;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/yandex/div/storage/database/StorageStatement;", "", "elementIds", "c", "(Ljava/util/Set;)Lcom/yandex/div/storage/database/StorageStatement;", "templateHash", "", "Lkotlin/ParameterName;", "name", "exists", "result", "g", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/database/StorageStatement;", "cardId", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/database/StorageStatement;", "Lcom/yandex/div/storage/database/ReadState;", "r", "reader", "h", "(Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/database/StorageStatement;", C13832nb.f102296q, "(Ljava/lang/String;Ljava/util/List;)Lcom/yandex/div/storage/database/StorageStatement;", "e", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class StorageStatements {

    /* JADX INFO: renamed from: a */
    public static final StorageStatements f136576a = new StorageStatements();

    private StorageStatements() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final String m124389b(Collection collection) {
        return CollectionsKt.m151091E0(collection, "', '", "('", "')", 0, null, null, 56, null);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ StorageStatement m124390j(StorageStatements storageStatements, String str, List list, Function1 function1, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            function1 = new Function1<List<? extends String>, Unit>() { // from class: com.yandex.div.storage.database.StorageStatements$replaceCards$1
                /* JADX INFO: renamed from: b */
                public final void m124403b(List failedTransactions) {
                    Intrinsics.m151744j(failedTransactions, "failedTransactions");
                    throw new SQLException("Insertion failed for cards with ids: " + CollectionsKt.m151091E0(failedTransactions, null, null, null, 0, null, null, 63, null));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m124403b((List) obj2);
                    return Unit.f175455a;
                }
            };
        }
        return storageStatements.m124398i(str, list, function1);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ StorageStatement m124391l(StorageStatements storageStatements, List list, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = new Function1<List<? extends String>, Unit>() { // from class: com.yandex.div.storage.database.StorageStatements$replaceRawJsons$1
                /* JADX INFO: renamed from: b */
                public final void m124407b(List failedTransactions) {
                    Intrinsics.m151744j(failedTransactions, "failedTransactions");
                    throw new SQLException("Insertion failed for raw jsons with ids: " + CollectionsKt.m151091E0(failedTransactions, null, null, null, 0, null, null, 63, null));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m124407b((List) obj2);
                    return Unit.f175455a;
                }
            };
        }
        return storageStatements.m124399k(list, function1);
    }

    /* JADX INFO: renamed from: c */
    public final StorageStatement m124392c(final Set elementIds) {
        Intrinsics.m151744j(elementIds, "elementIds");
        return new StorageStatement() { // from class: com.yandex.div.storage.database.StorageStatements$deleteRawJsons$1
            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                compiler.mo124368E("DELETE FROM raw_json WHERE raw_json_id IN " + StorageStatements.f136576a.m124389b(elementIds)).executeUpdateDelete();
            }

            public String toString() {
                return "Deleting raw jsons with ids: " + elementIds;
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public final StorageStatement m124393d() {
        return new StorageStatement() { // from class: com.yandex.div.storage.database.StorageStatements$deleteTemplatesWithoutLinksToCards$1
            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                compiler.mo124368E("\n    DELETE FROM template_references\n    WHERE group_id NOT IN\n        (SELECT group_id FROM cards)\n    ").executeUpdateDelete();
                compiler.mo124368E("\n    DELETE FROM templates\n    WHERE template_hash NOT IN\n        (SELECT DISTINCT template_hash FROM template_references)\n    ").executeUpdateDelete();
            }

            public String toString() {
                return "Deleting unused templates";
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public final StorageStatement m124394e() {
        return new StorageStatement() { // from class: com.yandex.div.storage.database.StorageStatements$dropAllTables$1
            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                ArrayList arrayList = new ArrayList();
                ReadState readStateMo124369a = compiler.mo124369a("SELECT name FROM sqlite_master WHERE type='table'", new String[0]);
                try {
                    Cursor cursorM124372a = readStateMo124369a.m124372a();
                    if (!cursorM124372a.moveToFirst()) {
                        CloseableKt.m151481a(readStateMo124369a, null);
                        return;
                    }
                    do {
                        String string = cursorM124372a.getString(cursorM124372a.getColumnIndexOrThrow("name"));
                        Intrinsics.m151743i(string, "cursor.getString(cursor.…lumnIndexOrThrow(\"name\"))");
                        arrayList.add(string);
                    } while (cursorM124372a.moveToNext());
                    Unit unit = Unit.f175455a;
                    CloseableKt.m151481a(readStateMo124369a, null);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        compiler.mo124368E("DROP TABLE IF EXISTS " + ((String) it.next())).execute();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(readStateMo124369a, th);
                        throw th2;
                    }
                }
            }

            public String toString() {
                return "Drop all database tables";
            }
        };
    }

    /* JADX INFO: renamed from: f */
    public final StorageStatement m124395f(final String cardId, final String groupId, final Function1 result) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(groupId, "groupId");
        Intrinsics.m151744j(result, "result");
        return new StorageStatement() { // from class: com.yandex.div.storage.database.StorageStatements$isCardExists$1
            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                ReadState readStateMo124369a = compiler.mo124369a("SELECT 1 FROM cards WHERE layout_id == '" + cardId + "' AND group_id == '" + groupId + '\'', new String[0]);
                try {
                    result.invoke(Boolean.valueOf(readStateMo124369a.m124372a().getCount() > 0));
                    Unit unit = Unit.f175455a;
                    CloseableKt.m151481a(readStateMo124369a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(readStateMo124369a, th);
                        throw th2;
                    }
                }
            }

            public String toString() {
                return "Check card '" + cardId + "' with group '" + groupId + "' exists";
            }
        };
    }

    /* JADX INFO: renamed from: g */
    public final StorageStatement m124396g(final String templateHash, final Function1 result) {
        Intrinsics.m151744j(templateHash, "templateHash");
        Intrinsics.m151744j(result, "result");
        return new StorageStatement() { // from class: com.yandex.div.storage.database.StorageStatements$isTemplateExists$1
            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                ReadState readStateMo124369a = compiler.mo124369a("SELECT 1 FROM templates WHERE template_hash == '" + templateHash + "' ", new String[0]);
                try {
                    result.invoke(Boolean.valueOf(readStateMo124369a.m124372a().getCount() > 0));
                    Unit unit = Unit.f175455a;
                    CloseableKt.m151481a(readStateMo124369a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(readStateMo124369a, th);
                        throw th2;
                    }
                }
            }

            public String toString() {
                return "Check template '" + templateHash + "' exists in group";
            }
        };
    }

    /* JADX INFO: renamed from: h */
    public final StorageStatement m124397h(final Function1 reader) {
        Intrinsics.m151744j(reader, "reader");
        return new StorageStatement() { // from class: com.yandex.div.storage.database.StorageStatements$readRawJsons$1
            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                ReadState readStateMo124369a = compiler.mo124369a("SELECT * FROM raw_json", new String[0]);
                try {
                    reader.invoke(readStateMo124369a);
                    CloseableKt.m151481a(readStateMo124369a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(readStateMo124369a, th);
                        throw th2;
                    }
                }
            }

            public String toString() {
                return "Selecting all raw jsons";
            }
        };
    }

    /* JADX INFO: renamed from: i */
    public final StorageStatement m124398i(final String groupId, final List cards, final Function1 onFailedTransactions) {
        Intrinsics.m151744j(groupId, "groupId");
        Intrinsics.m151744j(cards, "cards");
        Intrinsics.m151744j(onFailedTransactions, "onFailedTransactions");
        return new StorageStatement(cards, onFailedTransactions, groupId) { // from class: com.yandex.div.storage.database.StorageStatements$replaceCards$2

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Lazy cardIdsString;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ List f136589b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Function1 f136590c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ String f136591d;

            {
                this.f136589b = cards;
                this.f136590c = onFailedTransactions;
                this.f136591d = groupId;
                this.cardIdsString = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.yandex.div.storage.database.StorageStatements$replaceCards$2$cardIdsString$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return CollectionsKt.m151091E0(cards, null, null, null, 0, null, new Function1<RawDataAndMetadata, CharSequence>() { // from class: com.yandex.div.storage.database.StorageStatements$replaceCards$2$cardIdsString$2.1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final CharSequence invoke(RawDataAndMetadata it) {
                                Intrinsics.m151744j(it, "it");
                                return it.getId();
                            }
                        }, 31, null);
                    }
                });
            }

            /* JADX INFO: renamed from: b */
            private final String m124404b() {
                return (String) this.cardIdsString.getValue();
            }

            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                byte[] bytes;
                String string;
                Intrinsics.m151744j(compiler, "compiler");
                ArrayList arrayList = new ArrayList();
                SQLiteStatement sQLiteStatementMo124368E = compiler.mo124368E("INSERT OR REPLACE INTO cards VALUES (?, ?, ?, ?)");
                List<RawDataAndMetadata> list = this.f136589b;
                String str = this.f136591d;
                for (RawDataAndMetadata rawDataAndMetadata : list) {
                    String id = rawDataAndMetadata.getId();
                    String string2 = rawDataAndMetadata.getDivData().toString();
                    Intrinsics.m151743i(string2, "dataAndMetadata.divData.toString()");
                    Charset charset = Charsets.UTF_8;
                    byte[] bytes2 = string2.getBytes(charset);
                    Intrinsics.m151743i(bytes2, "this as java.lang.String).getBytes(charset)");
                    JSONObject metadata = rawDataAndMetadata.getMetadata();
                    if (metadata == null || (string = metadata.toString()) == null) {
                        bytes = null;
                    } else {
                        Intrinsics.m151743i(string, "toString()");
                        bytes = string.getBytes(charset);
                        Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
                    }
                    sQLiteStatementMo124368E.bindString(1, id);
                    SqlExtensionsKt.m124446a(sQLiteStatementMo124368E, 2, bytes2);
                    SqlExtensionsKt.m124446a(sQLiteStatementMo124368E, 3, bytes);
                    sQLiteStatementMo124368E.bindString(4, str);
                    if (sQLiteStatementMo124368E.executeInsert() < 0) {
                        arrayList.add(id);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f136590c.invoke(arrayList);
            }

            public String toString() {
                return "Replace cards (" + m124404b() + ")}";
            }
        };
    }

    /* JADX INFO: renamed from: k */
    public final StorageStatement m124399k(final List rawJsons, final Function1 onFailedTransactions) {
        Intrinsics.m151744j(rawJsons, "rawJsons");
        Intrinsics.m151744j(onFailedTransactions, "onFailedTransactions");
        return new StorageStatement(rawJsons, onFailedTransactions) { // from class: com.yandex.div.storage.database.StorageStatements$replaceRawJsons$2

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Lazy cardIdsString;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ List f136596b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Function1 f136597c;

            {
                this.f136596b = rawJsons;
                this.f136597c = onFailedTransactions;
                this.cardIdsString = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.yandex.div.storage.database.StorageStatements$replaceRawJsons$2$cardIdsString$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return CollectionsKt.m151091E0(rawJsons, null, null, null, 0, null, new Function1<RawJson, CharSequence>() { // from class: com.yandex.div.storage.database.StorageStatements$replaceRawJsons$2$cardIdsString$2.1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final CharSequence invoke(RawJson it) {
                                Intrinsics.m151744j(it, "it");
                                return it.getId();
                            }
                        }, 31, null);
                    }
                });
            }

            /* JADX INFO: renamed from: b */
            private final String m124408b() {
                return (String) this.cardIdsString.getValue();
            }

            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                ArrayList arrayList = new ArrayList();
                SQLiteStatement sQLiteStatementMo124368E = compiler.mo124368E("INSERT OR REPLACE INTO raw_json VALUES (?, ?)");
                for (RawJson rawJson : this.f136596b) {
                    sQLiteStatementMo124368E.bindString(1, rawJson.getId());
                    String string = rawJson.getData().toString();
                    Intrinsics.m151743i(string, "json.data.toString()");
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
                    sQLiteStatementMo124368E.bindBlob(2, bytes);
                    Long lValueOf = Long.valueOf(sQLiteStatementMo124368E.executeInsert());
                    if (lValueOf.longValue() >= 0) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        arrayList.add(rawJson.getId());
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f136597c.invoke(arrayList);
            }

            public String toString() {
                return "Replace raw jsons (" + m124408b() + ')';
            }
        };
    }

    /* JADX INFO: renamed from: m */
    public final StorageStatement m124400m(final List templates) {
        Intrinsics.m151744j(templates, "templates");
        return new StorageStatement() { // from class: com.yandex.div.storage.database.StorageStatements$writeTemplates$1
            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                SQLiteStatement sQLiteStatementMo124368E = compiler.mo124368E("INSERT OR IGNORE INTO templates VALUES (?, ?)");
                for (Template template : templates) {
                    sQLiteStatementMo124368E.bindString(1, template.getHash());
                    String string = template.getTemplate().toString();
                    Intrinsics.m151743i(string, "it.template.toString()");
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
                    sQLiteStatementMo124368E.bindBlob(2, bytes);
                    sQLiteStatementMo124368E.executeInsert();
                }
            }

            public String toString() {
                return "Write templates " + CollectionsKt.m151091E0(templates, null, null, null, 0, null, new Function1<Template, CharSequence>() { // from class: com.yandex.div.storage.database.StorageStatements$writeTemplates$1$toString$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final CharSequence invoke(Template it) {
                        Intrinsics.m151744j(it, "it");
                        return it.getId() + '/' + it.getHash();
                    }
                }, 31, null);
            }
        };
    }

    /* JADX INFO: renamed from: n */
    public final StorageStatement m124401n(final String groupId, final List templates) {
        Intrinsics.m151744j(groupId, "groupId");
        Intrinsics.m151744j(templates, "templates");
        return new StorageStatement() { // from class: com.yandex.div.storage.database.StorageStatements$writeTemplatesUsages$1
            @Override // com.yandex.div.storage.database.StorageStatement
            /* JADX INFO: renamed from: a */
            public void mo124382a(SqlCompiler compiler) {
                Intrinsics.m151744j(compiler, "compiler");
                SQLiteStatement sQLiteStatementMo124368E = compiler.mo124368E("INSERT OR IGNORE INTO template_references VALUES (?, ?, ?)");
                List<Template> list = templates;
                String str = groupId;
                for (Template template : list) {
                    sQLiteStatementMo124368E.bindString(1, str);
                    sQLiteStatementMo124368E.bindString(2, template.getId());
                    sQLiteStatementMo124368E.bindString(3, template.getHash());
                    sQLiteStatementMo124368E.executeInsert();
                }
            }

            public String toString() {
                return "Write template usages for " + groupId;
            }
        };
    }
}
