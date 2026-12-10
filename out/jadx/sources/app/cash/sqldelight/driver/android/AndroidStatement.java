package app.cash.sqldelight.driver.android;

import app.cash.sqldelight.p011db.SqlPreparedStatement;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lapp/cash/sqldelight/driver/android/AndroidStatement;", "Lapp/cash/sqldelight/db/SqlPreparedStatement;", "", "execute", "()J", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "sqldelight-android-driver_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface AndroidStatement extends SqlPreparedStatement {
    /* JADX INFO: renamed from: a */
    Object mo42656a(Function1 mapper);

    void close();

    long execute();
}
