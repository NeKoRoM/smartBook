package com.yandex.div.storage.database;

import android.database.SQLException;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.storage.DivDataRepository;
import com.yandex.div.storage.DivStorageErrorException;
import com.yandex.div.storage.util.SqlExtensionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u00142\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/storage/database/StorageStatementExecutor;", "", "Lkotlin/Function0;", "Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "dbProvider", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", PglCryptUtils.KEY_MESSAGE, "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "e", "(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/Void;", "Lcom/yandex/div/storage/DivDataRepository$ActionOnError;", "actionOnError", "", "Lcom/yandex/div/storage/database/StorageStatement;", "statements", "Lcom/yandex/div/storage/database/ExecutionResult;", "a", "(Lcom/yandex/div/storage/DivDataRepository$ActionOnError;[Lcom/yandex/div/storage/database/StorageStatement;)Lcom/yandex/div/storage/database/ExecutionResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([Lcom/yandex/div/storage/database/StorageStatement;)Lcom/yandex/div/storage/database/ExecutionResult;", "Lkotlin/jvm/functions/Function0;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class StorageStatementExecutor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 dbProvider;

    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f136575a;

        static {
            int[] iArr = new int[DivDataRepository.ActionOnError.values().length];
            try {
                iArr[DivDataRepository.ActionOnError.ABORT_TRANSACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivDataRepository.ActionOnError.SKIP_ELEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f136575a = iArr;
        }
    }

    public StorageStatementExecutor(Function0 dbProvider) {
        Intrinsics.m151744j(dbProvider, "dbProvider");
        this.dbProvider = dbProvider;
    }

    /* JADX INFO: renamed from: c */
    private static final void m124383c(Ref.ObjectRef objectRef, Ref.IntRef intRef, StorageStatement[] storageStatementArr, DivDataRepository.ActionOnError actionOnError, StorageStatementExecutor storageStatementExecutor, List list, ClosableSqlCompiler closableSqlCompiler, StorageStatement storageStatement) {
        try {
            storageStatement.mo124382a(closableSqlCompiler);
        } catch (SQLException e3) {
            m124384d(objectRef, intRef, storageStatementArr, actionOnError, storageStatementExecutor, list, e3);
        } catch (IllegalStateException e4) {
            m124384d(objectRef, intRef, storageStatementArr, actionOnError, storageStatementExecutor, list, e4);
        }
    }

    /* JADX INFO: renamed from: d */
    private static final void m124384d(Ref.ObjectRef objectRef, Ref.IntRef intRef, StorageStatement[] storageStatementArr, DivDataRepository.ActionOnError actionOnError, StorageStatementExecutor storageStatementExecutor, List list, Exception exc) {
        String str = "Exception at statement '" + objectRef.f175969b + "' (" + intRef.f175967b + " out " + storageStatementArr.length + ')';
        int i3 = WhenMappings.f136575a[actionOnError.ordinal()];
        if (i3 == 1) {
            storageStatementExecutor.m124385e(str, exc);
            throw new KotlinNothingValueException();
        }
        if (i3 != 2) {
            return;
        }
        list.add(new DivStorageErrorException(str, exc, null, 4, null));
    }

    /* JADX INFO: renamed from: e */
    private final Void m124385e(String message, Exception exception) {
        throw new SQLException(message, exception);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0091 A[PHI: r20
      0x0091: PHI (r20v4 com.yandex.div.storage.database.DatabaseOpenHelper$Database) = 
      (r20v3 com.yandex.div.storage.database.DatabaseOpenHelper$Database)
      (r20v5 com.yandex.div.storage.database.DatabaseOpenHelper$Database)
      (r20v14 com.yandex.div.storage.database.DatabaseOpenHelper$Database)
     binds: [B:42:0x00d3, B:49:0x00ed, B:23:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX INFO: renamed from: a */
    public final ExecutionResult m124386a(DivDataRepository.ActionOnError actionOnError, StorageStatement... statements) throws Throwable {
        ClosableSqlCompiler closableSqlCompiler;
        IllegalStateException illegalStateException;
        ClosableSqlCompiler closableSqlCompiler2;
        DatabaseOpenHelper.Database database;
        SQLException sQLException;
        DatabaseOpenHelper.Database database2;
        Intrinsics.m151744j(actionOnError, "actionOnError");
        Intrinsics.m151744j(statements, "statements");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.f175967b = 1;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList arrayList = new ArrayList();
        DatabaseOpenHelper.Database database3 = null;
        try {
            try {
                DatabaseOpenHelper.Database database4 = (DatabaseOpenHelper.Database) this.dbProvider.invoke();
                try {
                    ClosableSqlCompiler closableSqlCompiler3 = new ClosableSqlCompiler(database4);
                    try {
                        database4.mo124360z();
                        int length = statements.length;
                        int i3 = 0;
                        while (i3 < length) {
                            StorageStatement storageStatement = statements[i3];
                            objectRef.f175969b = storageStatement;
                            int i4 = i3;
                            int i5 = length;
                            closableSqlCompiler2 = closableSqlCompiler3;
                            database = database4;
                            try {
                                m124383c(objectRef, intRef, statements, actionOnError, this, arrayList, closableSqlCompiler3, storageStatement);
                                intRef.f175967b++;
                                i3 = i4 + 1;
                                length = i5;
                                closableSqlCompiler3 = closableSqlCompiler2;
                                database4 = database;
                            } catch (SQLException e3) {
                                e = e3;
                                sQLException = e;
                                arrayList.add(new DivStorageErrorException("Error during statements execution.", sQLException, null, 4, null));
                                if (database != null) {
                                    SqlExtensionsKt.m124448c(database);
                                }
                                if (closableSqlCompiler2 != null) {
                                    closableSqlCompiler2.close();
                                }
                                if (database != null) {
                                    SqlExtensionsKt.m124447b(database);
                                }
                                return new ExecutionResult(arrayList);
                            } catch (IllegalStateException e4) {
                                e = e4;
                                illegalStateException = e;
                                arrayList.add(new DivStorageErrorException("Error during statements execution.", illegalStateException, null, 4, null));
                                if (database != null) {
                                    SqlExtensionsKt.m124448c(database);
                                }
                                if (closableSqlCompiler2 != null) {
                                    closableSqlCompiler2.close();
                                }
                                if (database != null) {
                                    SqlExtensionsKt.m124447b(database);
                                }
                                return new ExecutionResult(arrayList);
                            }
                        }
                        closableSqlCompiler2 = closableSqlCompiler3;
                        database = database4;
                        database.mo124355B();
                        SqlExtensionsKt.m124448c(database);
                        closableSqlCompiler2.close();
                    } catch (SQLException e5) {
                        e = e5;
                        closableSqlCompiler2 = closableSqlCompiler3;
                        database = database4;
                    } catch (IllegalStateException e6) {
                        e = e6;
                        closableSqlCompiler2 = closableSqlCompiler3;
                        database = database4;
                    } catch (Throwable th) {
                        th = th;
                        closableSqlCompiler = closableSqlCompiler3;
                        database2 = database4;
                        database3 = database2;
                        if (database3 != null) {
                            SqlExtensionsKt.m124448c(database3);
                        }
                        if (closableSqlCompiler != null) {
                            closableSqlCompiler.close();
                        }
                        if (database3 != null) {
                            SqlExtensionsKt.m124447b(database3);
                        }
                        throw th;
                    }
                } catch (SQLException e7) {
                    database = database4;
                    sQLException = e7;
                    closableSqlCompiler2 = null;
                } catch (IllegalStateException e8) {
                    database = database4;
                    illegalStateException = e8;
                    closableSqlCompiler2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    database2 = database4;
                    closableSqlCompiler = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (SQLException e9) {
            sQLException = e9;
            closableSqlCompiler2 = null;
            database = null;
        } catch (IllegalStateException e10) {
            illegalStateException = e10;
            closableSqlCompiler2 = null;
            database = null;
        } catch (Throwable th4) {
            th = th4;
            closableSqlCompiler = null;
            if (database3 != null) {
                SqlExtensionsKt.m124448c(database3);
            }
            if (closableSqlCompiler != null) {
                closableSqlCompiler.close();
            }
            if (database3 != null) {
                SqlExtensionsKt.m124447b(database3);
            }
            throw th;
        }
        SqlExtensionsKt.m124447b(database);
        return new ExecutionResult(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final ExecutionResult m124387b(StorageStatement... statements) {
        Intrinsics.m151744j(statements, "statements");
        return m124386a(DivDataRepository.ActionOnError.ABORT_TRANSACTION, (StorageStatement[]) Arrays.copyOf(statements, statements.length));
    }
}
