package com.kursx.smartbook.shared.dto;

import com.kursx.smartbook.common.UserDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/UserResponse;", "Lcom/kursx/smartbook/common/UserDto;", "a", "(Lcom/kursx/smartbook/shared/dto/UserResponse;)Lcom/kursx/smartbook/common/UserDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/common/UserDto;)Lcom/kursx/smartbook/shared/dto/UserResponse;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UserResponseKt {
    /* JADX INFO: renamed from: a */
    public static final UserDto m108678a(UserResponse userResponse) {
        Intrinsics.m151744j(userResponse, "<this>");
        return new UserDto(userResponse.getId(), userResponse.getEmail(), userResponse.getSubscription(), userResponse.getPurchases(), userResponse.getSubscriptionEnd(), userResponse.getConfirmed(), userResponse.getSharing(), userResponse.getHasPassword());
    }

    /* JADX INFO: renamed from: b */
    public static final UserResponse m108679b(UserDto userDto) {
        Intrinsics.m151744j(userDto, "<this>");
        return new UserResponse(userDto.getId(), userDto.getEmail(), userDto.getSubscription(), userDto.getPurchases(), userDto.getSubscriptionEnd(), userDto.getConfirmed(), userDto.getSharing(), userDto.getHasPassword());
    }
}
