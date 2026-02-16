angular.module("incidentApp")
.controller("DetailController", function ($scope, $routeParams, IncidentService) {

    $scope.incident = {};
    $scope.loading = true;
    $scope.successMessage = "";
    $scope.errorMessage = "";

    var id = $routeParams.id;

    IncidentService.getById(id)
        .then(function (response) {
            $scope.incident = response.data;
            $scope.loading = false;
        })
        .catch(function () {
            $scope.errorMessage = "Incident not found.";
            $scope.loading = false;
        });

    $scope.update = function () {

        $scope.successMessage = "";
        $scope.errorMessage = "";

        IncidentService.update(id, {
            status: $scope.incident.status,
            severity: $scope.incident.severity,
            owner: $scope.incident.owner,
            summary: $scope.incident.summary
        })
        .then(function (response) {
            $scope.incident = response.data;
            $scope.successMessage = "Incident updated successfully.";
        })
        .catch(function () {
            $scope.errorMessage = "Failed to update incident.";
        });
    };

});
