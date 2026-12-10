package app.cash.sqldelight;

import app.cash.sqldelight.p011db.SqlDriver;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u001e\u0010\u0014\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00130\u0011H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lapp/cash/sqldelight/BaseTransacterImpl;", "", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "R", "Lapp/cash/sqldelight/Transacter$Transaction;", "transaction", "enclosing", "", "thrownException", "returnValue", "o", "(Lapp/cash/sqldelight/Transacter$Transaction;Lapp/cash/sqldelight/Transacter$Transaction;Ljava/lang/Throwable;Ljava/lang/Object;)Ljava/lang/Object;", "", "identifier", "Lkotlin/Function1;", "", "", "tableProvider", C13832nb.f102296q, "(ILkotlin/jvm/functions/Function1;)V", "count", "l", "(I)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lapp/cash/sqldelight/db/SqlDriver;", "m", "()Lapp/cash/sqldelight/db/SqlDriver;", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class BaseTransacterImpl {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SqlDriver driver;

    public BaseTransacterImpl(SqlDriver driver) {
        Intrinsics.m151744j(driver, "driver");
        this.driver = driver;
    }

    /* JADX INFO: renamed from: l */
    protected final String m42576l(int count) {
        if (count == 0) {
            return "()";
        }
        StringBuilder sb = new StringBuilder(count + 2);
        sb.append("(?");
        int i3 = count - 1;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(",?");
        }
        sb.append(')');
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    protected final SqlDriver getDriver() {
        return this.driver;
    }

    /* JADX INFO: renamed from: n */
    protected final void m42578n(int identifier, Function1 tableProvider) {
        Intrinsics.m151744j(tableProvider, "tableProvider");
        final Transacter.Transaction transactionMo42648n0 = this.driver.mo42648n0();
        if (transactionMo42648n0 != null) {
            if (transactionMo42648n0.getRegisteredQueries().add(Integer.valueOf(identifier))) {
                tableProvider.invoke(new Function1<String, Unit>() { // from class: app.cash.sqldelight.BaseTransacterImpl$notifyQueries$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.f175455a;
                    }

                    public final void invoke(String it) {
                        Intrinsics.m151744j(it, "it");
                        transactionMo42648n0.getPendingTables().add(it);
                    }
                });
            }
        } else {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            tableProvider.invoke(new Function1<String, Unit>() { // from class: app.cash.sqldelight.BaseTransacterImpl$notifyQueries$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.f175455a;
                }

                public final void invoke(String it) {
                    Intrinsics.m151744j(it, "it");
                    linkedHashSet.add(it);
                }
            });
            SqlDriver sqlDriver = this.driver;
            String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
            sqlDriver.mo42645L1((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    /* JADX INFO: renamed from: o */
    protected final Object m42579o(Transacter.Transaction transaction, Transacter.Transaction enclosing, Throwable thrownException, Object returnValue) throws Throwable {
        Intrinsics.m151744j(transaction, "transaction");
        boolean z2 = false;
        if (enclosing != null) {
            if (transaction.getSuccessful() && transaction.getChildrenSuccessful()) {
                z2 = true;
            }
            enclosing.m42608n(z2);
            enclosing.getPostCommitHooks().addAll(transaction.getPostCommitHooks());
            enclosing.getPostRollbackHooks().addAll(transaction.getPostRollbackHooks());
            enclosing.getRegisteredQueries().addAll(transaction.getRegisteredQueries());
            enclosing.getPendingTables().addAll(transaction.getPendingTables());
        } else if (transaction.getSuccessful() && transaction.getChildrenSuccessful()) {
            if (!transaction.getPendingTables().isEmpty()) {
                SqlDriver sqlDriver = this.driver;
                String[] strArr = (String[]) transaction.getPendingTables().toArray(new String[0]);
                sqlDriver.mo42645L1((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            transaction.getPendingTables().clear();
            transaction.getRegisteredQueries().clear();
            Iterator it = transaction.getPostCommitHooks().iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            transaction.getPostCommitHooks().clear();
        } else {
            try {
                Iterator it2 = transaction.getPostRollbackHooks().iterator();
                while (it2.hasNext()) {
                    ((Function0) it2.next()).invoke();
                }
                transaction.getPostRollbackHooks().clear();
            } catch (Throwable th) {
                if (thrownException == null) {
                    throw th;
                }
                throw new Throwable("Exception while rolling back from an exception.\nOriginal exception: " + thrownException + "\nwith cause " + thrownException.getCause() + "\n\nRollback exception: " + th, th);
            }
        }
        if (enclosing == null && (thrownException instanceof RollbackException)) {
            return ((RollbackException) thrownException).getValue();
        }
        if (thrownException == null) {
            return returnValue;
        }
        throw thrownException;
    }
}
