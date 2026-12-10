package com.yandex.div.storage;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.storage.database.DatabaseOpenHelper;
import com.yandex.div.storage.database.DatabaseOpenHelperProvider;
import com.yandex.div.storage.database.ExecutionResult;
import com.yandex.div.storage.database.Migration;
import com.yandex.div.storage.database.ReadState;
import com.yandex.div.storage.database.SingleTransactionDataSavePerformer;
import com.yandex.div.storage.database.StorageStatementExecutor;
import com.yandex.div.storage.database.StorageStatements;
import com.yandex.div.storage.rawjson.RawJson;
import com.yandex.div.storage.util.SqlExtensionsKt;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0010\u0018\u0000 a2\u00020\u0001:\u0003bcdB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0013¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u0010H\u0013¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\u0019*\u00060\u0015j\u0002`\u00162\u0006\u0010\u0017\u001a\u00020\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010!\u001a\u00020 2\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0010¢\u0006\u0002\b\u001eH\u0013¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\u00020$*\u00020\u001d2\u0006\u0010#\u001a\u00020\u0006H\u0012¢\u0006\u0004\b%\u0010&J\u0013\u0010)\u001a\u00020(*\u00020'H\u0012¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u001cH\u0017¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020,2\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020$H\u0017¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020,2\u0006\u0010+\u001a\u00020\u001cH\u0017¢\u0006\u0004\b3\u0010.J\u0017\u00104\u001a\u00020,2\u0006\u0010+\u001a\u00020\u001cH\u0017¢\u0006\u0004\b4\u0010.J%\u00109\u001a\u0002082\f\u00105\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u00107\u001a\u000206H\u0017¢\u0006\u0004\b9\u0010:J#\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0;2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0017¢\u0006\u0004\b<\u0010=J#\u0010?\u001a\u00020>2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u0010H\u0017¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b<\u0010HR\u0014\u0010L\u001a\u00020J8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bF\u0010KR \u0010S\u001a\u00020M8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bC\u0010N\u0012\u0004\bQ\u0010R\u001a\u0004\bO\u0010PR\u0014\u0010V\u001a\u00020T8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b?\u0010UR2\u0010]\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0X\u0012\u0004\u0012\u00020Y0W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010Z\u001a\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020Y8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006e"}, m150671d2 = {"Lcom/yandex/div/storage/DivStorageImpl;", "Lcom/yandex/div/storage/DivStorage;", "Landroid/content/Context;", "context", "Lcom/yandex/div/storage/database/DatabaseOpenHelperProvider;", "openHelperProvider", "", "databaseNamePrefix", "<init>", "(Landroid/content/Context;Lcom/yandex/div/storage/database/DatabaseOpenHelperProvider;Ljava/lang/String;)V", "", "rawJsonIds", "", "Lcom/yandex/div/storage/rawjson/RawJson;", "l", "(Ljava/util/Set;)Ljava/util/List;", "Lkotlin/Function1;", "", "predicate", "m", "(Lkotlin/jvm/functions/Function1;)Ljava/util/Set;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "actionDesc", "cardId", "Lcom/yandex/div/storage/DivStorageErrorException;", "z", "(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)Lcom/yandex/div/storage/DivStorageErrorException;", "Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "Landroid/database/Cursor;", "Lkotlin/ExtensionFunctionType;", "func", "Lcom/yandex/div/storage/database/ReadState;", "w", "(Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/database/ReadState;", "columnName", "", "s", "(Landroid/database/Cursor;Ljava/lang/String;)I", "", "Lorg/json/JSONObject;", "y", "([B)Lorg/json/JSONObject;", "db", "", "u", "(Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;)V", "oldVersion", "newVersion", "v", "(Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;II)V", C13832nb.f102296q, TtmlNode.TAG_P, "rawJsons", "Lcom/yandex/div/storage/DivDataRepository$ActionOnError;", "actionOnError", "Lcom/yandex/div/storage/database/ExecutionResult;", "e", "(Ljava/util/List;Lcom/yandex/div/storage/DivDataRepository$ActionOnError;)Lcom/yandex/div/storage/database/ExecutionResult;", "Lcom/yandex/div/storage/DivStorage$LoadDataResult;", "a", "(Ljava/util/Set;)Lcom/yandex/div/storage/DivStorage$LoadDataResult;", "Lcom/yandex/div/storage/DivStorage$RemoveResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/DivStorage$RemoveResult;", "id", "groupId", "c", "(Ljava/lang/String;Ljava/lang/String;)Z", "templateHash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "Ljava/lang/String;", "dbName", "Lcom/yandex/div/storage/database/DatabaseOpenHelper;", "Lcom/yandex/div/storage/database/DatabaseOpenHelper;", "openHelper", "Lcom/yandex/div/storage/database/StorageStatementExecutor;", "Lcom/yandex/div/storage/database/StorageStatementExecutor;", "r", "()Lcom/yandex/div/storage/database/StorageStatementExecutor;", "getStatementExecutor$annotations", "()V", "statementExecutor", "Lcom/yandex/div/storage/database/SingleTransactionDataSavePerformer;", "Lcom/yandex/div/storage/database/SingleTransactionDataSavePerformer;", "dataSaveUseCase", "", "Lkotlin/Pair;", "Lcom/yandex/div/storage/database/Migration;", "Ljava/util/Map;", CampaignEx.JSON_KEY_AD_Q, "()Ljava/util/Map;", "migrations", "f", "Lcom/yandex/div/storage/database/Migration;", "defaultDropAllMigration", "g", "Companion", "CursorDrivenRawDataAndMetadata", "CursorDrivenRawJson", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivStorageImpl implements DivStorage {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String dbName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DatabaseOpenHelper openHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StorageStatementExecutor statementExecutor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SingleTransactionDataSavePerformer dataSaveUseCase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map migrations;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Migration defaultDropAllMigration;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/storage/DivStorageImpl$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Collection;)Ljava/lang/String;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m124304b(Collection collection) {
            return CollectionsKt.m151091E0(collection, "', '", "('", "')", 0, null, null, 56, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/storage/DivStorageImpl$CursorDrivenRawDataAndMetadata;", "Lcom/yandex/div/storage/RawDataAndMetadata;", "Ljava/io/Closeable;", "Landroid/database/Cursor;", "cursor", "<init>", "(Lcom/yandex/div/storage/DivStorageImpl;Landroid/database/Cursor;)V", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/database/Cursor;", "c", "()Landroid/database/Cursor;", "", "Z", "cursorInvalid", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Lorg/json/JSONObject;", "f", "Lkotlin/Lazy;", "a", "()Lorg/json/JSONObject;", "divData", "g", "getMetadata", TtmlNode.TAG_METADATA, "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    final class CursorDrivenRawDataAndMetadata implements RawDataAndMetadata, Closeable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Cursor cursor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean cursorInvalid;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String id;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Lazy divData;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Lazy metadata;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ DivStorageImpl f136474h;

        public CursorDrivenRawDataAndMetadata(final DivStorageImpl divStorageImpl, Cursor cursor) {
            Intrinsics.m151744j(cursor, "cursor");
            this.f136474h = divStorageImpl;
            this.cursor = cursor;
            String string = cursor.getString(divStorageImpl.m124291s(cursor, "layout_id"));
            Intrinsics.m151741g(string);
            this.id = string;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
            this.divData = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<JSONObject>() { // from class: com.yandex.div.storage.DivStorageImpl$CursorDrivenRawDataAndMetadata$divData$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final JSONObject invoke() {
                    if (this.f136475g.cursorInvalid) {
                        throw new IllegalStateException("Data no longer valid!");
                    }
                    DivStorageImpl divStorageImpl2 = divStorageImpl;
                    byte[] blob = this.f136475g.getCursor().getBlob(divStorageImpl.m124291s(this.f136475g.getCursor(), "card_data"));
                    Intrinsics.m151743i(blob, "cursor.getBlob(cursor.indexOf(COLUMN_CARD_DATA))");
                    return divStorageImpl2.m124295y(blob);
                }
            });
            this.metadata = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<JSONObject>() { // from class: com.yandex.div.storage.DivStorageImpl$CursorDrivenRawDataAndMetadata$metadata$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final JSONObject invoke() {
                    if (this.f136477g.cursorInvalid) {
                        throw new IllegalStateException("Data no longer valid!");
                    }
                    Cursor cursor2 = this.f136477g.getCursor();
                    int iM124291s = divStorageImpl.m124291s(this.f136477g.getCursor(), TtmlNode.TAG_METADATA);
                    byte[] blob = cursor2.isNull(iM124291s) ? null : cursor2.getBlob(iM124291s);
                    if (blob != null) {
                        return divStorageImpl.m124295y(blob);
                    }
                    return null;
                }
            });
        }

        @Override // com.yandex.div.storage.RawDataAndMetadata
        /* JADX INFO: renamed from: a */
        public JSONObject getDivData() {
            return (JSONObject) this.divData.getValue();
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Cursor getCursor() {
            return this.cursor;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.cursorInvalid = true;
        }

        @Override // com.yandex.div.storage.RawDataAndMetadata
        public String getId() {
            return this.id;
        }

        @Override // com.yandex.div.storage.RawDataAndMetadata
        public JSONObject getMetadata() {
            return (JSONObject) this.metadata.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div/storage/DivStorageImpl$CursorDrivenRawJson;", "Lcom/yandex/div/storage/rawjson/RawJson;", "Ljava/io/Closeable;", "Landroid/database/Cursor;", "cursor", "<init>", "(Lcom/yandex/div/storage/DivStorageImpl;Landroid/database/Cursor;)V", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/database/Cursor;", "()Landroid/database/Cursor;", "", "c", "Z", "cursorInvalid", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Lorg/json/JSONObject;", "f", "Lkotlin/Lazy;", "getData", "()Lorg/json/JSONObject;", "data", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    final class CursorDrivenRawJson implements RawJson, Closeable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Cursor cursor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean cursorInvalid;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String id;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Lazy data;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ DivStorageImpl f136483g;

        public CursorDrivenRawJson(final DivStorageImpl divStorageImpl, Cursor cursor) {
            Intrinsics.m151744j(cursor, "cursor");
            this.f136483g = divStorageImpl;
            this.cursor = cursor;
            String string = cursor.getString(divStorageImpl.m124291s(cursor, "raw_json_id"));
            Intrinsics.m151743i(string, "cursor.getString(cursor.…exOf(COLUMN_RAW_JSON_ID))");
            this.id = string;
            this.data = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<JSONObject>() { // from class: com.yandex.div.storage.DivStorageImpl$CursorDrivenRawJson$data$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final JSONObject invoke() {
                    if (this.f136484g.cursorInvalid) {
                        throw new IllegalStateException("Data no longer valid!");
                    }
                    DivStorageImpl divStorageImpl2 = divStorageImpl;
                    byte[] blob = this.f136484g.getCursor().getBlob(divStorageImpl.m124291s(this.f136484g.getCursor(), "raw_json_data"));
                    Intrinsics.m151743i(blob, "cursor.getBlob(cursor.in…Of(COLUMN_RAW_JSON_DATA))");
                    return divStorageImpl2.m124295y(blob);
                }
            });
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Cursor getCursor() {
            return this.cursor;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.cursorInvalid = true;
        }

        @Override // com.yandex.div.storage.rawjson.RawJson
        public JSONObject getData() {
            return (JSONObject) this.data.getValue();
        }

        @Override // com.yandex.div.storage.rawjson.RawJson
        public String getId() {
            return this.id;
        }
    }

    public DivStorageImpl(Context context, DatabaseOpenHelperProvider openHelperProvider, String databaseNamePrefix) {
        String str;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(openHelperProvider, "openHelperProvider");
        Intrinsics.m151744j(databaseNamePrefix, "databaseNamePrefix");
        if (databaseNamePrefix.length() == 0) {
            str = "div-storage.db";
        } else {
            str = databaseNamePrefix + "-div-storage.db";
        }
        String str2 = str;
        this.dbName = str2;
        this.openHelper = openHelperProvider.mo124340a(context, str2, 3, new DivStorageImpl$openHelper$1(this), new DivStorageImpl$openHelper$2(this));
        this.statementExecutor = new StorageStatementExecutor(new Function0<DatabaseOpenHelper.Database>() { // from class: com.yandex.div.storage.DivStorageImpl$statementExecutor$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DatabaseOpenHelper.Database invoke() {
                return this.f136502g.openHelper.getWritableDatabase();
            }
        });
        this.dataSaveUseCase = new SingleTransactionDataSavePerformer(getStatementExecutor());
        this.migrations = MapsKt.m151196g(TuplesKt.m150704a(TuplesKt.m150704a(2, 3), new Migration() { // from class: com.yandex.div.storage.c
            @Override // com.yandex.div.storage.database.Migration
            /* JADX INFO: renamed from: a */
            public final void mo124351a(DatabaseOpenHelper.Database database) {
                DivStorageImpl.m124292t(database);
            }
        }));
        this.defaultDropAllMigration = new Migration() { // from class: com.yandex.div.storage.d
            @Override // com.yandex.div.storage.database.Migration
            /* JADX INFO: renamed from: a */
            public final void mo124351a(DatabaseOpenHelper.Database database) {
                DivStorageImpl.m124290o(this.f136539a, database);
            }
        };
    }

    /* JADX INFO: renamed from: A */
    static /* synthetic */ DivStorageErrorException m124281A(DivStorageImpl divStorageImpl, Exception exc, String str, String str2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toStorageException");
        }
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        return divStorageImpl.m124296z(exc, str, str2);
    }

    /* JADX INFO: renamed from: l */
    private List m124288l(final Set rawJsonIds) {
        ArrayList arrayList = new ArrayList(rawJsonIds.size());
        ReadState readStateM124293w = m124293w(new Function1<DatabaseOpenHelper.Database, Cursor>() { // from class: com.yandex.div.storage.DivStorageImpl$collectsRawJsons$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Cursor invoke(DatabaseOpenHelper.Database readStateFor) {
                Intrinsics.m151744j(readStateFor, "$this$readStateFor");
                return readStateFor.rawQuery("\n    SELECT raw_json_id, raw_json_data\n    FROM raw_json\n    WHERE raw_json_id IN\n " + DivStorageImpl.INSTANCE.m124304b(rawJsonIds), new String[0]);
            }
        });
        try {
            Cursor cursorM124372a = readStateM124293w.m124372a();
            if (cursorM124372a.getCount() != 0 && cursorM124372a.moveToFirst()) {
                do {
                    CursorDrivenRawJson cursorDrivenRawJson = new CursorDrivenRawJson(this, cursorM124372a);
                    arrayList.add(new RawJson.Ready(cursorDrivenRawJson.getId(), cursorDrivenRawJson.getData()));
                    cursorDrivenRawJson.close();
                } while (cursorM124372a.moveToNext());
            }
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(readStateM124293w, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(readStateM124293w, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private Set m124289m(final Function1 predicate) {
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        getStatementExecutor().m124387b(StorageStatements.f136576a.m124397h(new Function1<ReadState, Unit>() { // from class: com.yandex.div.storage.DivStorageImpl$collectsRawJsonsIdsFor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m124314b(ReadState it) {
                Intrinsics.m151744j(it, "it");
                Cursor cursorM124372a = it.m124372a();
                if (cursorM124372a.getCount() == 0 || !cursorM124372a.moveToFirst()) {
                    return;
                }
                do {
                    DivStorageImpl.CursorDrivenRawJson cursorDrivenRawJson = new DivStorageImpl.CursorDrivenRawJson(this.f136487g, cursorM124372a);
                    if (((Boolean) predicate.invoke(cursorDrivenRawJson)).booleanValue()) {
                        linkedHashSet.add(cursorDrivenRawJson.getId());
                    }
                    cursorDrivenRawJson.close();
                } while (cursorM124372a.moveToNext());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m124314b((ReadState) obj);
                return Unit.f175455a;
            }
        }));
        return linkedHashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m124290o(DivStorageImpl this$0, DatabaseOpenHelper.Database db) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(db, "db");
        this$0.m124298p(db);
        this$0.m124297n(db);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public int m124291s(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        throw new IllegalStateException("Column '" + str + "' not found in cursor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m124292t(DatabaseOpenHelper.Database db) {
        Intrinsics.m151744j(db, "db");
        try {
            db.mo124358H("\n    CREATE TABLE IF NOT EXISTS raw_json(\n    raw_json_id TEXT NOT NULL PRIMARY KEY,\n    raw_json_data BLOB NULLABLE)");
        } catch (SQLException e3) {
            throw new SQLException("Create \"raw_json\" table", e3);
        }
    }

    /* JADX INFO: renamed from: w */
    private ReadState m124293w(final Function1 func) {
        final DatabaseOpenHelper.Database readableDatabase = this.openHelper.getReadableDatabase();
        return new ReadState(new Function0<Unit>() { // from class: com.yandex.div.storage.DivStorageImpl$readStateFor$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168518invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168518invoke() {
                SqlExtensionsKt.m124447b(readableDatabase);
            }
        }, new Provider() { // from class: com.yandex.div.storage.b
            @Override // javax.inject.Provider
            public final Object get() {
                return DivStorageImpl.m124294x(readableDatabase, func);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Cursor m124294x(DatabaseOpenHelper.Database db, Function1 func) {
        Intrinsics.m151744j(db, "$db");
        Intrinsics.m151744j(func, "$func");
        return (Cursor) func.invoke(db);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public JSONObject m124295y(byte[] bArr) {
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.m151743i(UTF_8, "UTF_8");
        return new JSONObject(new String(bArr, UTF_8));
    }

    /* JADX INFO: renamed from: z */
    private DivStorageErrorException m124296z(Exception exc, String str, String str2) {
        return new DivStorageErrorException("Unexpected exception on database access: " + str, exc, str2);
    }

    @Override // com.yandex.div.storage.DivStorage
    /* JADX INFO: renamed from: a */
    public DivStorage.LoadDataResult mo124258a(Set rawJsonIds) {
        Intrinsics.m151744j(rawJsonIds, "rawJsonIds");
        String str = "Read raw jsons with ids: " + rawJsonIds;
        ArrayList arrayList = new ArrayList();
        List listN = CollectionsKt.m151042n();
        try {
            listN = m124288l(rawJsonIds);
        } catch (SQLException e3) {
            arrayList.add(m124281A(this, e3, str, null, 2, null));
        } catch (IllegalStateException e4) {
            arrayList.add(m124281A(this, e4, str, null, 2, null));
        }
        return new DivStorage.LoadDataResult(listN, arrayList);
    }

    @Override // com.yandex.div.storage.DivStorage
    /* JADX INFO: renamed from: b */
    public boolean mo124259b(String templateHash) throws DivStorageErrorException {
        Intrinsics.m151744j(templateHash, "templateHash");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ExecutionResult executionResultM124387b = getStatementExecutor().m124387b(StorageStatements.f136576a.m124396g(templateHash, new Function1<Boolean, Unit>() { // from class: com.yandex.div.storage.DivStorageImpl$isTemplateExists$executionResult$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m124318b(boolean z2) {
                booleanRef.f175962b = z2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m124318b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
        if (executionResultM124387b.m124371b() || executionResultM124387b.getErrors().isEmpty()) {
            return booleanRef.f175962b;
        }
        throw m124281A(this, (Exception) CollectionsKt.m151148u0(executionResultM124387b.getErrors()), "Check template " + templateHash + " exists", null, 2, null);
    }

    @Override // com.yandex.div.storage.DivStorage
    /* JADX INFO: renamed from: c */
    public boolean mo124260c(String id, String groupId) throws DivStorageErrorException {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(groupId, "groupId");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ExecutionResult executionResultM124387b = getStatementExecutor().m124387b(StorageStatements.f136576a.m124395f(id, groupId, new Function1<Boolean, Unit>() { // from class: com.yandex.div.storage.DivStorageImpl$isCardExists$executionResult$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m124317b(boolean z2) {
                booleanRef.f175962b = z2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m124317b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
        if (executionResultM124387b.m124371b() || executionResultM124387b.getErrors().isEmpty()) {
            return booleanRef.f175962b;
        }
        throw m124296z((Exception) CollectionsKt.m151148u0(executionResultM124387b.getErrors()), "Check card exists", id);
    }

    @Override // com.yandex.div.storage.DivStorage
    /* JADX INFO: renamed from: d */
    public DivStorage.RemoveResult mo124261d(Function1 predicate) {
        Intrinsics.m151744j(predicate, "predicate");
        Set setM124289m = m124289m(predicate);
        return new DivStorage.RemoveResult(setM124289m, getStatementExecutor().m124386a(DivDataRepository.ActionOnError.SKIP_ELEMENT, StorageStatements.f136576a.m124392c(setM124289m)).getErrors());
    }

    @Override // com.yandex.div.storage.DivStorage
    /* JADX INFO: renamed from: e */
    public ExecutionResult mo124262e(List rawJsons, DivDataRepository.ActionOnError actionOnError) {
        Intrinsics.m151744j(rawJsons, "rawJsons");
        Intrinsics.m151744j(actionOnError, "actionOnError");
        return this.dataSaveUseCase.m124378f(rawJsons, actionOnError);
    }

    /* JADX INFO: renamed from: n */
    public void m124297n(DatabaseOpenHelper.Database db) {
        Intrinsics.m151744j(db, "db");
        try {
            db.mo124358H("\n    CREATE TABLE IF NOT EXISTS cards(\n    layout_id TEXT NOT NULL PRIMARY KEY,\n    card_data BLOB NULLABLE,\n    metadata BLOB NULLABLE,\n    group_id TEXT NOT NULL)");
            db.mo124358H("\n    CREATE TABLE IF NOT EXISTS template_references(\n    group_id TEXT NOT NULL,\n    template_id TEXT NOT NULL,\n    template_hash TEXT NOT NULL,\n    PRIMARY KEY(group_id, template_id))");
            db.mo124358H("\n    CREATE TABLE IF NOT EXISTS templates(\n    template_hash TEXT NOT NULL PRIMARY KEY,\n    template_data BLOB NULLABLE)");
            db.mo124358H("\n    CREATE TABLE IF NOT EXISTS raw_json(\n    raw_json_id TEXT NOT NULL PRIMARY KEY,\n    raw_json_data BLOB NULLABLE)");
        } catch (SQLException e3) {
            throw new SQLException("Create tables", e3);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m124298p(final DatabaseOpenHelper.Database db) {
        Intrinsics.m151744j(db, "db");
        new StorageStatementExecutor(new Function0<DatabaseOpenHelper.Database>() { // from class: com.yandex.div.storage.DivStorageImpl$dropTables$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DatabaseOpenHelper.Database invoke() {
                return db;
            }
        }).m124387b(StorageStatements.f136576a.m124394e());
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public Map getMigrations() {
        return this.migrations;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public StorageStatementExecutor getStatementExecutor() {
        return this.statementExecutor;
    }

    /* JADX INFO: renamed from: u */
    public void m124301u(DatabaseOpenHelper.Database db) {
        Intrinsics.m151744j(db, "db");
        m124297n(db);
    }

    /* JADX INFO: renamed from: v */
    public void m124302v(DatabaseOpenHelper.Database db, int oldVersion, int newVersion) {
        Intrinsics.m151744j(db, "db");
        KAssert kAssert = KAssert.f135472a;
        Integer numValueOf = Integer.valueOf(newVersion);
        if (Assert.m123228q()) {
            Assert.m123215d("", numValueOf, 3);
        }
        if (oldVersion == 3) {
            return;
        }
        Migration migration = (Migration) getMigrations().get(TuplesKt.m150704a(Integer.valueOf(oldVersion), Integer.valueOf(newVersion)));
        if (migration == null) {
            migration = this.defaultDropAllMigration;
        }
        try {
            migration.mo124351a(db);
        } catch (SQLException e3) {
            KAssert kAssert2 = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123223l("Migration from " + oldVersion + " to " + newVersion + " throws exception", e3);
            }
            this.defaultDropAllMigration.mo124351a(db);
        }
    }
}
