package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class WithdrawalResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(WithdrawalResources)

    @Path("/withdrawal")
    static void withdrawal() {
        logger.info("Service withdrawal called")
    }
}
