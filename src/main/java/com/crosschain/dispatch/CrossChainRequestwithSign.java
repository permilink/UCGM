package com.crosschain.dispatch;

import com.crosschain.common.entity.CommonChainRequest;
import com.crosschain.common.entity.CommonChainRequestwithSign;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrossChainRequestwithSign {
    private CommonChainRequestwithSign srcChainRequest;
    private CommonChainRequestwithSign desChainRequest;
    private String group;
    private String requestId;
}
