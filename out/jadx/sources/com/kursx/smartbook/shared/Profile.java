package com.kursx.smartbook.shared;

import com.kursx.smartbook.common.ProfileConnector;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.dto.UserResponse;
import com.kursx.smartbook.shared.dto.UserResponseKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\"\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Profile;", "Lcom/kursx/smartbook/common/ProfileConnector;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "secretPrefs", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Lcom/kursx/smartbook/shared/EncrDataImpl;Lkotlinx/serialization/json/Json;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Lcom/kursx/smartbook/common/UserDto;", "userDto", "a", "(Lcom/kursx/smartbook/common/UserDto;)V", "", "e", "()Z", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "Lkotlinx/serialization/json/Json;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "c", "Lkotlinx/coroutines/flow/MutableStateFlow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/coroutines/flow/MutableStateFlow;", "_user", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "user", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Profile implements ProfileConnector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final EncrDataImpl secretPrefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableStateFlow _user;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final StateFlow user;

    public Profile(EncrDataImpl secretPrefs, Json json) {
        Intrinsics.m151744j(secretPrefs, "secretPrefs");
        Intrinsics.m151744j(json, "json");
        this.secretPrefs = secretPrefs;
        this.json = json;
        UserDto userDtoM108678a = null;
        this._user = StateFlowKt.m159308a(null);
        this.user = FlowKt.m159099c(get_user());
        MutableStateFlow mutableStateFlow = get_user();
        String strM108257l = secretPrefs.m108257l();
        if (strM108257l != null) {
            json.getSerializersModule();
            userDtoM108678a = UserResponseKt.m108678a((UserResponse) json.mo159885d(UserResponse.INSTANCE.serializer(), strM108257l));
        }
        mutableStateFlow.setValue(userDtoM108678a);
    }

    /* JADX INFO: renamed from: a */
    public void m108394a(UserDto userDto) {
        Intrinsics.m151744j(userDto, "userDto");
        get_user().setValue(userDto);
        EncrDataImpl encrDataImpl = this.secretPrefs;
        Json json = this.json;
        UserResponse userResponseM108679b = UserResponseKt.m108679b(userDto);
        json.getSerializersModule();
        encrDataImpl.m108269y(json.mo159884c(UserResponse.INSTANCE.serializer(), userResponseM108679b));
    }

    /* JADX INFO: renamed from: b */
    public final void m108395b() {
        this.secretPrefs.m108264t();
        get_user().setValue(null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public StateFlow getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public MutableStateFlow get_user() {
        return this._user;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m108398e() {
        UserDto userDto = (UserDto) getUser().getValue();
        if ((userDto != null ? userDto.getSubscriptionEnd() : null) == null) {
            UserDto userDto2 = (UserDto) getUser().getValue();
            if ((userDto2 != null ? userDto2.getPurchases() : null) == null) {
                return false;
            }
        }
        return true;
    }
}
