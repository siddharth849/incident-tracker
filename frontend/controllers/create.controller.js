angular.module("incidentApp")
.controller("CreateController", function ($scope, $location, IncidentService) {

    $scope.incident = {
        severity: "SEV3",
        status: "OPEN"
    };

    $scope.errorMessage = "";

    $scope.create = function () {

        IncidentService.create($scope.incident)
            .then(function () {
                $location.path("/");
            })
            .catch(function () {
                $scope.errorMessage = "Failed to create incident.";
            });

    };

});
