(function ($, $document) {
    "use strict";

    $document.on("dialog-ready", function () {

        var $type = $("coral-select[name='./fragmentType']");
        var $cfPath = $("input[name='./cfPath']");
        var $xfPath = $("input[name='./xfPath']");
        var $variation = $("coral-select[name='./variation']");

        function toggleFields() {
            if ($type.val() === "cf") {
                $cfPath.closest(".coral-Form-fieldwrapper").show();
                $xfPath.closest(".coral-Form-fieldwrapper").hide();
            } else {
                $xfPath.closest(".coral-Form-fieldwrapper").show();
                $cfPath.closest(".coral-Form-fieldwrapper").hide();
            }
        }

        function loadVariations() {
            var path = ($type.val() === "cf") ? $cfPath.val() : $xfPath.val();

            if (!path) return;

            $.ajax({
                url: "/bin/fragment/variations",
                data: { path: path },
                success: function (data) {
                    $variation.empty();
                    data.forEach(function (v) {
                        $variation.append(new Coral.Select.Item({
                            label: v,
                            value: v
                        }));
                    });
                }
            });
        }

        toggleFields();
        loadVariations();

        $type.on("change", toggleFields);
        $cfPath.on("change", loadVariations);
        $xfPath.on("change", loadVariations);
    });

})(jQuery, jQuery(document));
