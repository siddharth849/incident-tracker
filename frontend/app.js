var app = angular.module("incidentApp", ["ngRoute"]);

app.config(function ($routeProvider) {

    $routeProvider
        .when("/", {
            templateUrl: "views/list.html",
            controller: "ListController"
        })
        .when("/incident/:id", {
            templateUrl: "views/detail.html",
            controller: "DetailController"
        })
        .when("/create", {
            templateUrl: "views/create.html",
            controller: "CreateController"
        })
        .otherwise({
            redirectTo: "/"
        });

});
